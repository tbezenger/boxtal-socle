package com.boxtal.socle.spring;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * Configuration du socle, préfixe {@code boxtal.socle}.
 *
 * <p>Les valeurs par défaut doivent être raisonnables : un service qui ne
 * configure rien doit démarrer avec un comportement correct.</p>
 */
@ConfigurationProperties(prefix = "boxtal.socle")
public class BoxtalSocleProperties {

    /**
     * Adresse du service catalogue, formaté pour le client REST.
     */
    private String catalogBaseUrl;

    /**
     * Nom de l'en-tête de corrélation propagé entre services.
     */
    private String correlationHeader = "X-Correlation-Id";

    public String getCatalogBaseUrl() {
        return catalogBaseUrl;
    }

    public void setCatalogBaseUrl(String catalogBaseUrl) {
        this.catalogBaseUrl = catalogBaseUrl;
    }

    public String getCorrelationHeader() {
        return correlationHeader;
    }

    public void setCorrelationHeader(String correlationHeader) {
        this.correlationHeader = correlationHeader;
    }
}
