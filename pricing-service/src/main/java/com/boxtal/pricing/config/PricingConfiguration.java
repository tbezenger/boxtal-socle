package com.boxtal.pricing.config;

import com.boxtal.socle.spring.CatalogClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;

/**
 * Reprise locale du client du catalogue.
 *
 * <p>Le starter du socle ne fournit rien ici (aucun bean ne charge), on a
 * donc déclaré le client à la main. À revoir quand le socle sera réparé.</p>
 */
@Configuration
public class PricingConfiguration {

    @Bean
    public RestTemplate catalogRestTemplate() {
        return new RestTemplate();
    }

    @Bean
    public CatalogClient catalogClient() {
        return new CatalogClient(catalogRestTemplate());
    }
}
