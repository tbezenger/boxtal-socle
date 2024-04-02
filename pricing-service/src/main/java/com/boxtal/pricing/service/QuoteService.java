package com.boxtal.pricing.service;

import com.boxtal.socle.contract.Carrier;
import com.boxtal.socle.contract.QuoteRequest;
import com.boxtal.socle.contract.QuoteResponse;
import com.boxtal.socle.core.Money;
import com.boxtal.socle.spring.CatalogClient;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

/**
 * Calcul du devis. Le métier est volontairement trivial : prix = prise en
 * charge + poids + délai.
 */
@Service
public class QuoteService {

    private static final long PICKUP_FEE_MINOR = 490;
    private static final long FEE_PER_DELAY_DAY_MINOR = 250;

    private final CatalogClient catalogClient;

    public QuoteService(CatalogClient catalogClient) {
        this.catalogClient = catalogClient;
    }

    public QuoteResponse quote(QuoteRequest request) {
        List<Carrier> carriers = catalogClient.getCarriers();

        Carrier carrier = carriers.stream()
                .filter(c -> c.getMaxWeightGrams() >= request.getWeightGrams())
                .min(Comparator.comparingInt(Carrier::getDelayDays))
                .orElseThrow(() -> new IllegalStateException("Aucun transporteur pour " + request.getWeightGrams() + " g"));

        long amountMinor = PICKUP_FEE_MINOR
                + request.getWeightGrams()
                + carrier.getDelayDays() * FEE_PER_DELAY_DAY_MINOR;

        // Le montant transite par Money (commons-core) pour la devise.
        Money amount = Money.ofMinor(amountMinor, "EUR");

        return new QuoteResponse(carrier.getCode(), amount.getAmountMinor(), amount.getCurrency(), carrier.getDelayDays());
    }
}
