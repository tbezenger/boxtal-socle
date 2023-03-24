package com.boxtal.socle.contract;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;

import java.util.Objects;

/**
 * Transporteur du catalogue, tel qu'échangé entre services.
 */
public final class Carrier {

    private final String code;
    private final String label;
    private final int maxWeightGrams;
    private final int delayDays;

    @JsonCreator
    public Carrier(
            @JsonProperty("code") String code,
            @JsonProperty("label") String label,
            @JsonProperty("maxWeightGrams") int maxWeightGrams,
            @JsonProperty("delayDays") int delayDays) {
        this.code = Objects.requireNonNull(code, "code");
        this.label = Objects.requireNonNull(label, "label");
        this.maxWeightGrams = maxWeightGrams;
        this.delayDays = delayDays;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getMaxWeightGrams() {
        return maxWeightGrams;
    }

    public int getDelayDays() {
        return delayDays;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Carrier)) return false;
        Carrier carrier = (Carrier) o;
        return maxWeightGrams == carrier.maxWeightGrams
                && delayDays == carrier.delayDays
                && code.equals(carrier.code)
                && label.equals(carrier.label);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code, label, maxWeightGrams, delayDays);
    }

    @Override
    public String toString() {
        return "Carrier{" + code + ", " + label + "}";
    }
}
