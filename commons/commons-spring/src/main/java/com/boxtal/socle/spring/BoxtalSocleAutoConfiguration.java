package com.boxtal.socle.spring;

import com.boxtal.socle.contract.BoxtalObjectMapper;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.boot.autoconfigure.AutoConfiguration;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.boot.web.client.RestTemplateCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

/**
 * Auto-configuration du socle : client du catalogue et propagation du
 * correlation-id.
 *
 * <p>Double registration : ce starter doit charger sur les applications
 * Spring Boot 2 (spring.factories) comme sur les applications Spring Boot 3
 * (AutoConfiguration.imports).</p>
 */
@AutoConfiguration
@ConditionalOnClass(RestTemplate.class)
@ConditionalOnProperty(prefix = "boxtal.socle", name = "enabled", havingValue = "true")
@EnableConfigurationProperties(BoxtalSocleProperties.class)
public class BoxtalSocleAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean(RestTemplateCustomizer.class)
    public RestTemplateCustomizer boxtalCorrelationIdCustomizer(BoxtalSocleProperties properties) {
        return new CorrelationIdRestTemplateCustomizer(properties.getCorrelationHeader());
    }

    @Bean
    @ConditionalOnMissingBean(CatalogClient.class)
    public CatalogClient boxtalCatalogClient(RestTemplateBuilder builder, BoxtalSocleProperties properties) {
        RestTemplate rest = builder
                .rootUri(properties.getCatalogBaseUrl())
                .build();
        return new CatalogClient(rest);
    }

    @Bean
    @ConditionalOnMissingBean(name = "boxtalObjectMapper")
    public ObjectMapper boxtalObjectMapper() {
        return BoxtalObjectMapper.create();
    }
}
