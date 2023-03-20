package com.boxtal.socle.core;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Currency;
import java.util.Objects;

/**
 * Montant monétaire en unités mineures (centimes), avec sa devise.
 *
 * <p>Framework-agnostique et compatible Java 8 : consommé par toutes les
 * stacks, y compris les services v1.</p>
 */
public final class Money implements Comparable<Money> {

    private final long amountMinor;
    private final String currency;

    private Money(long amountMinor, String currency) {
        if (currency == null || currency.length() != 3) {
            throw new IllegalArgumentException("Devise invalide : " + currency);
        }
        this.amountMinor = amountMinor;
        this.currency = currency;
    }

    public static Money ofMinor(long amountMinor, String currency) {
        return new Money(amountMinor, currency);
    }

    public static Money of(BigDecimal amount, String currency) {
        Currency cur = Currency.getInstance(currency);
        long minor = amount
                .movePointRight(cur.getDefaultFractionDigits())
                .setScale(0, RoundingMode.HALF_UP)
                .longValueExact();
        return new Money(minor, currency);
    }

    public long getAmountMinor() {
        return amountMinor;
    }

    public String getCurrency() {
        return currency;
    }

    public Money add(Money other) {
        requireSameCurrency(other);
        return new Money(amountMinor + other.amountMinor, currency);
    }

    public Money multiply(int factor) {
        return new Money(amountMinor * factor, currency);
    }

    public BigDecimal toMajor() {
        return BigDecimal.valueOf(amountMinor, 2);
    }

    private void requireSameCurrency(Money other) {
        if (!currency.equals(other.currency)) {
            throw new IllegalArgumentException(
                    "Devises incompatibles : " + currency + " / " + other.currency);
        }
    }

    @Override
    public int compareTo(Money other) {
        requireSameCurrency(other);
        return Long.compare(amountMinor, other.amountMinor);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Money)) return false;
        Money money = (Money) o;
        return amountMinor == money.amountMinor && currency.equals(money.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(amountMinor, currency);
    }

    @Override
    public String toString() {
        return toMajor().toPlainString() + " " + currency;
    }
}
