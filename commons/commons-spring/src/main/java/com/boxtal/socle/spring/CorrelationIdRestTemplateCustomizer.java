package com.boxtal.socle.spring;

import org.slf4j.MDC;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.web.client.RestTemplate;

import org.springframework.boot.web.client.RestTemplateCustomizer;

import java.io.IOException;
import java.util.UUID;

/**
 * Propage le correlation-id sur les appels sortants, pour tracer une requête
 * d'un service à l'autre quelle que soit la stack.
 */
public class CorrelationIdRestTemplateCustomizer implements RestTemplateCustomizer {

    static final String MDC_KEY = "correlationId";

    private final String headerName;

    public CorrelationIdRestTemplateCustomizer(String headerName) {
        this.headerName = headerName;
    }

    @Override
    public void customize(RestTemplate restTemplate) {
        restTemplate.getInterceptors().add(new ClientHttpRequestInterceptor() {
            @Override
            public ClientHttpResponse intercept(HttpRequest request, byte[] body,
                                                ClientHttpRequestExecution execution) throws IOException {
                String correlationId = MDC.get(MDC_KEY);
                if (correlationId == null) {
                    correlationId = UUID.randomUUID().toString();
                    MDC.put(MDC_KEY, correlationId);
                }
                request.getHeaders().add(headerName, correlationId);
                return execution.execute(request, body);
            }
        });
    }
}
