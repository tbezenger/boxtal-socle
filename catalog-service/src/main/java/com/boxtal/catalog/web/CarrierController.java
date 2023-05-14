package com.boxtal.catalog.web;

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
    public List<CarrierView> carriers() {
        return Arrays.asList(
                new CarrierView("CHRN", "Chronopost", 30, 1, "FR-IDF"),
                new CarrierView("UPST", "UPS", 70, 2, "EU"),
                new CarrierView("GLS", "GLS", 50, 3, "FR"));
    }
}
