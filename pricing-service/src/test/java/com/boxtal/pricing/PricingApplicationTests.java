package com.boxtal.pricing;

import com.boxtal.socle.contract.Carrier;
import com.boxtal.socle.contract.QuoteRequest;
import com.boxtal.socle.contract.QuoteResponse;
import com.boxtal.socle.spring.CatalogClient;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * Charge le contexte complet de pricing (stack v3) : les beans du starter du
 * socle doivent être fournis par l'auto-configuration, sans déclaration locale.
 */
@SpringBootTest
@AutoConfigureMockMvc
class PricingApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CatalogClient catalogClient;

    @Autowired
    private com.boxtal.pricing.service.QuoteService quoteService;

    @Test
    void le_contexte_demarre_avec_les_beans_du_starter() {
        // Le simple fait d'arriver ici prouve que l'auto-configuration du
        // starter fournit CatalogClient sur une application Spring Boot 3.
    }

    @Test
    void ne_calcule_pas_de_devis_sans_token() throws Exception {
        mockMvc.perform(post("/api/v1/quotes")
                        .contentType("application/json")
                        .content("{\"fromPostalCode\":\"75001\",\"toPostalCode\":\"59240\",\"weightGrams\":5000}"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    @WithMockUser(roles = "NOTREADER")
    void ne_calcule_pas_de_devis_avec_token_sans_role_reader() throws Exception {
        mockMvc.perform(post("/api/v1/quotes")
                        .contentType("application/json")
                        .content("{\"fromPostalCode\":\"75001\",\"toPostalCode\":\"59240\",\"weightGrams\":5000}"))
                .andExpect(status().isForbidden());
    }

    @Test
    @WithMockUser(roles = "PRICING.READ")
    void calcule_un_devis_a_partir_du_catalogue() throws Exception {
        given(catalogClient.getCarriers()).willReturn(Arrays.asList(
                new Carrier("CHRN", "Chronopost", 30000, 1, null),
                new Carrier("UPST", "UPS", 70000, 2, null)));

        mockMvc.perform(post("/api/v1/quotes")
                        .contentType("application/json")
                        .content("{\"fromPostalCode\":\"75001\",\"toPostalCode\":\"59240\",\"weightGrams\":5000}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.carrierCode").value("CHRN"))
                .andExpect(jsonPath("$.amountMinor").value(490 + 5000 + 250))
                .andExpect(jsonPath("$.currency").value("EUR"))
                .andExpect(jsonPath("$.delayDays").value(1));
    }

    @Test
    void choisit_le_transporteur_le_plus_rapide_qui_accepte_le_poids() {
        given(catalogClient.getCarriers()).willReturn(Arrays.asList(
                new Carrier("UPST", "UPS", 70000, 2, null),
                new Carrier("CHRN", "Chronopost", 30000, 1, null)));

        QuoteResponse response = quoteService.quote(
                new QuoteRequest("75001", "59240", 5000));

        assertThat(response.getCarrierCode()).isEqualTo("CHRN");
    }

    @Test
    void rejette_un_colis_trop_lourd_pour_tous_les_transporteurs() {
        given(catalogClient.getCarriers()).willReturn(Arrays.asList(
                new Carrier("CHRN", "Chronopost", 30000, 1, null)));

        assertThatThrownBy(() -> quoteService.quote(
                new QuoteRequest("75001", "59240", 90000)))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Aucun transporteur");
    }
}
