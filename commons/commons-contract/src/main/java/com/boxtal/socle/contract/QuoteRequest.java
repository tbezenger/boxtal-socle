package com.boxtal.socle.contract;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import javax.validation.constraints.NotNull;
import java.util.Objects;

/**
 * Demande de devis d'expédition.
 */
public final class QuoteRequest {

    private final String fromPostalCode;
    private final String toPostalCode;
    private final int weightGrams;

    @JsonCreator
    public QuoteRequest(
            @JsonProperty("fromPostalCode") @NotNull String fromPostalCode,
            @JsonProperty("toPostalCode") @NotNull String toPostalCode,
            @JsonProperty("weightGrams") @NotNull int weightGrams) {
        this.fromPostalCode = Objects.requireNonNull(fromPostalCode, "fromPostalCode");
        this.toPostalCode = Objects.requireNonNull(toPostalCode, "toPostalCode");
        this.weightGrams = weightGrams;
    }

    public String getFromPostalCode() {
        return fromPostalCode;
    }

    public String getToPostalCode() {
        return toPostalCode;
    }

    public int getWeightGrams() {
        return weightGrams;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof QuoteRequest)) return false;
        QuoteRequest that = (QuoteRequest) o;
        return weightGrams == that.weightGrams
                && fromPostalCode.equals(that.fromPostalCode)
                && toPostalCode.equals(that.toPostalCode);
    }

    @Override
    public int hashCode() {
        return Objects.hash(fromPostalCode, toPostalCode, weightGrams);
    }
}
