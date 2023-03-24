package com.boxtal.socle.contract;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Devis d'expédition calculé par pricing.
 */
public final class QuoteResponse {

    private final String carrierCode;
    private final long amountMinor;
    private final String currency;
    private final int delayDays;

    @JsonCreator
    public QuoteResponse(
            @JsonProperty("carrierCode") String carrierCode,
            @JsonProperty("amountMinor") long amountMinor,
            @JsonProperty("currency") String currency,
            @JsonProperty("delayDays") int delayDays) {
        this.carrierCode = Objects.requireNonNull(carrierCode, "carrierCode");
        this.amountMinor = amountMinor;
        this.currency = Objects.requireNonNull(currency, "currency");
        this.delayDays = delayDays;
    }

    public String getCarrierCode() {
        return carrierCode;
    }

    public long getAmountMinor() {
        return amountMinor;
    }

    public String getCurrency() {
        return currency;
    }

    public int getDelayDays() {
        return delayDays;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof QuoteResponse)) return false;
        QuoteResponse that = (QuoteResponse) o;
        return amountMinor == that.amountMinor
                && delayDays == that.delayDays
                && carrierCode.equals(that.carrierCode)
                && currency.equals(that.currency);
    }

    @Override
    public int hashCode() {
        return Objects.hash(carrierCode, amountMinor, currency, delayDays);
    }
}
