package com.boxtal.socle.core;

/**
 * Normalisation des codes postaux utilisés par le devis d'expédition.
 *
 * <p>Framework-agnostique et compatible Java 8.</p>
 */
public final class PostalCodes {

    private PostalCodes() {
    }

    /**
     * Normalise un code postal français : espaces superflus retirés,
     * cinq chiffres attendus.
     *
     * @param codePostal le code postal brut, tel que saisi par l'utilisateur
     * @return le code postal normalisé
     * @throws IllegalArgumentException si le code est absent ou invalide
     */
    public static String normalize(String codePostal) {
        if (codePostal == null || codePostal.trim().isEmpty()) {
            throw new IllegalArgumentException("Code postal absent");
        }
        String normalized = codePostal.trim();
        if (!normalized.matches("\\d{5}")) {
            throw new IllegalArgumentException("Code postal invalide : " + normalized);
        }
        return normalized;
    }
}
