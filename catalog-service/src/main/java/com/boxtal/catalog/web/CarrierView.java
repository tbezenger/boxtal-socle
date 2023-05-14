package com.boxtal.catalog.web;

/**
 * Vue REST d'un transporteur, exposée par le catalogue.
 *
 * <p>Champ ajouté en v1.1 : {@code zone} (zone de collecte).</p>
 */
public class CarrierView {

    private String code;
    private String label;
    private int maxWeightKg;
    private int delayDays;
    private String zone;

    public CarrierView() {
    }

    public CarrierView(String code, String label, int maxWeightKg, int delayDays, String zone) {
        this.code = code;
        this.label = label;
        this.maxWeightKg = maxWeightKg;
        this.delayDays = delayDays;
        this.zone = zone;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getMaxWeightKg() {
        return maxWeightKg;
    }

    public void setMaxWeightKg(int maxWeightKg) {
        this.maxWeightKg = maxWeightKg;
    }

    public int getDelayDays() {
        return delayDays;
    }

    public void setDelayDays(int delayDays) {
        this.delayDays = delayDays;
    }

    public String getZone() {
        return zone;
    }

    public void setZone(String zone) {
        this.zone = zone;
    }
}
