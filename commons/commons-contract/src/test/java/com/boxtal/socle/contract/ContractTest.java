package com.boxtal.socle.contract;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ContractTest {

    @Test
    void les_dto_portent_leurs_valeurs() {
        QuoteRequest request = new QuoteRequest("75001", "59240", 5000);
        assertThat(request.getFromPostalCode()).isEqualTo("75001");
        assertThat(request.getToPostalCode()).isEqualTo("59240");
        assertThat(request.getWeightGrams()).isEqualTo(5000);
    }
}
