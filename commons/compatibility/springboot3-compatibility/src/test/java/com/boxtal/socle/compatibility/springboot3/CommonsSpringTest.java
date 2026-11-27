package com.boxtal.socle.compatibility.springboot3;

import com.boxtal.socle.spring.CatalogClient;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.context.runner.ApplicationContextRunner;
import org.springframework.boot.web.client.RestTemplateCustomizer;

import static org.assertj.core.api.Assertions.assertThat;


class CommonsSpringTest {

    @EnableAutoConfiguration
    static class EnableAutoConfigTestConfiguration {
    }

    @Test
    void shouldLoadViaAutoConfigurationImports() {
        new ApplicationContextRunner()
                .withUserConfiguration(EnableAutoConfigTestConfiguration.class)
                .withPropertyValues("boxtal.socle.enabled=true")
                .run(context -> {
                    assertThat(context).hasSingleBean(CatalogClient.class);
                    assertThat(context).hasSingleBean(RestTemplateCustomizer.class);
                });
    }
}
