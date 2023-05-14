package com.boxtal.catalog;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class CatalogContractTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void expose_les_transporteurs() throws Exception {
        mockMvc.perform(get("/api/v1/carriers"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].code").value("CHRN"))
                .andExpect(jsonPath("$[0].label").value("Chronopost"))
                .andExpect(jsonPath("$[0].max_weight_kg").value(30))
                .andExpect(jsonPath("$[0].delay_days").value(1))
                .andExpect(jsonPath("$[0].zone").value("FR-IDF"));
    }
}
