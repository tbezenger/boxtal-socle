package com.boxtal.socle.core;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class MoneyTest {

    @Test
    void ofMinor_conserve_le_montant_et_la_devise() {
        Money money = Money.ofMinor(1490, "EUR");
        assertThat(money.getAmountMinor()).isEqualTo(1490);
        assertThat(money.getCurrency()).isEqualTo("EUR");
        assertThat(money.toMajor()).isEqualByComparingTo(new BigDecimal("14.90"));
    }

    @Test
    void add_additionne_les_montants_mineurs() {
        Money a = Money.ofMinor(1490, "EUR");
        Money b = Money.ofMinor(510, "EUR");
        assertThat(a.add(b)).isEqualTo(Money.ofMinor(2000, "EUR"));
    }

    @Test
    void add_rejette_les_devises_incompatibles() {
        Money a = Money.ofMinor(1490, "EUR");
        Money b = Money.ofMinor(1490, "USD");
        assertThatThrownBy(() -> a.add(b))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Devises incompatibles");
    }

    @Test
    void multiply_multiplie_sans_perte() {
        assertThat(Money.ofMinor(333, "EUR").multiply(3))
                .isEqualTo(Money.ofMinor(999, "EUR"));
    }

    @Test
    void of_convertit_en_unites_mineures_avec_arrondi_half_up() {
        assertThat(Money.of(new BigDecimal("12.345"), "EUR")).isEqualTo(Money.ofMinor(1235, "EUR"));
        assertThat(Money.of(new BigDecimal("0.005"), "EUR")).isEqualTo(Money.ofMinor(1, "EUR"));
    }

    @Test
    void devise_invalide_rejetee() {
        assertThatThrownBy(() -> Money.ofMinor(100, "euro"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
