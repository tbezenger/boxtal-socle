package com.boxtal.catalog.web;

import com.boxtal.socle.contract.Carrier;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/carriers")
public class CarrierController {

    /**
     * Transporteurs du catalogue. Données en dur volontairement : le métier
     * n'est pas le sujet du service.
     */
    @GetMapping
    public List<Carrier> carriers() {
        return Arrays.asList(
                new Carrier("CHRN", "Chronopost", 30000, 1, "FR-IDF"),
                new Carrier("UPST", "UPS", 70000, 2, "EU"),
                new Carrier("GLS", "GLS", 50000, 3, "FR"));
    }
}
