package com.boxtal.socle.core;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class PostalCodesTest {

    @Test
    void normalise_en_retirant_les_espaces() {
        assertThat(PostalCodes.normalize(" 75001 ")).isEqualTo("75001");
    }

    @Test
    void accepte_un_code_correct() {
        assertThat(PostalCodes.normalize("59240")).isEqualTo("59240");
    }

    @Test
    void rejette_un_code_absent() {
        assertThatThrownBy(() -> PostalCodes.normalize("   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("absent");
        assertThatThrownBy(() -> PostalCodes.normalize(null))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void rejette_un_code_trop_court_ou_trop_long() {
        assertThatThrownBy(() -> PostalCodes.normalize("7500"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("invalide");
        assertThatThrownBy(() -> PostalCodes.normalize("750011"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("invalide");
    }

    @Test
    void rejette_les_caracteres_non_numeriques() {
        assertThatThrownBy(() -> PostalCodes.normalize("75A01"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
