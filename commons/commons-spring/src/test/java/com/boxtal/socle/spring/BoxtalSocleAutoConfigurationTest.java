package com.boxtal.socle.spring;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.boot.web.client.RestTemplateCustomizer;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Vérifie le comportement de l'auto-configuration du starter.
 *
 * <p>Activer explicitement le starter : {@code boxtal.socle.enabled=true}.</p>
 */
class BoxtalSocleAutoConfigurationTest {

    private final ApplicationContextRunner runner = new ApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(
                    org.springframework.boot.autoconfigure.web.client.RestTemplateAutoConfiguration.class,
                    BoxtalSocleAutoConfiguration.class));

    @Test
    void le_starter_fournit_les_beans_quand_il_est_active() {
        // starter activé explicitement par le service consommateur
        runner.withPropertyValues("boxtal.socle.enabled=true")
                .run(context -> {
                    assertThat(context).hasSingleBean(CatalogClient.class);
                    assertThat(context).hasSingleBean(RestTemplateCustomizer.class);
                });
    }

    @Test
    void le_starter_peut_etre_desactive_explicitement() {
        runner.withPropertyValues("boxtal.socle.enabled=false")
                .run(context -> assertThat(context).doesNotHaveBean(CatalogClient.class));
    }
}
