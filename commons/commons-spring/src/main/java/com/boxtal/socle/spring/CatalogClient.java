package com.boxtal.socle.spring;

import com.boxtal.socle.contract.Carrier;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

import java.util.Collections;
import java.util.List;
import java.util.Objects;

/**
 * Client du service catalogue, exposé par le starter du socle.
 */
public class CatalogClient {

    private final RestTemplate rest;

    public CatalogClient(RestTemplate rest) {
        this.rest = Objects.requireNonNull(rest, "rest");
    }

    public List<Carrier> getCarriers() {
        ResponseEntity<List<Carrier>> response =
                rest.exchange("/api/v1/carriers", HttpMethod.GET, null,
                        new ParameterizedTypeReference<List<Carrier>>() {
                        });
        List<Carrier> carriers = response.getBody();
        return carriers == null ? Collections.<Carrier>emptyList() : carriers;
    }
}
