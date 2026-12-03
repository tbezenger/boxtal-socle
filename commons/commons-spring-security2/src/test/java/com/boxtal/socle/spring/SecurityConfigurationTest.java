package com.boxtal.socle.spring;

import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.AutoConfigurations;
import org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration;
import org.springframework.boot.autoconfigure.security.servlet.SecurityFilterAutoConfiguration;
import org.springframework.boot.autoconfigure.web.servlet.DispatcherServletAutoConfiguration;
import org.springframework.boot.autoconfigure.web.servlet.WebMvcAutoConfiguration;
import org.springframework.boot.test.context.runner.WebApplicationContextRunner;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.mockito.Mockito.mock;
import static org.springframework.security.test.web.servlet.request.SecurityMockMvcRequestPostProcessors.jwt;
import static org.springframework.security.test.web.servlet.setup.SecurityMockMvcConfigurers.springSecurity;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class SecurityConfigurationTest {

    private final WebApplicationContextRunner contextRunner = new WebApplicationContextRunner()
            .withConfiguration(AutoConfigurations.of(
                    DispatcherServletAutoConfiguration.class,
                    SecurityAutoConfiguration.class,
                    SecurityFilterAutoConfiguration.class,
                    WebMvcAutoConfiguration.class,
                    SecurityConfiguration.class
            ))
            .withBean(JwtDecoder.class, () -> mock(JwtDecoder.class))
            .withUserConfiguration(DummyController.class);

    @Test
    void shouldAcceptUnauthenticatedRequestOnActuatorEndpoint() {
        contextRunner.run(context -> {
            MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(context)
                    .apply(springSecurity())
                    .build();

            mockMvc.perform(get("/actuator/info"))
                    .andExpect(status().isOk());
        });
    }

    @Test
    void shouldRejectUnauthenticatedRequestOnProtectedEndpoint() {
        contextRunner.run(context -> {
            MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(context)
                    .apply(springSecurity())
                    .build();

            mockMvc.perform(get("/api/private"))
                    .andExpect(status().isUnauthorized());
        });
    }

    @Test
    @WithMockUser
    void shouldAcceptAuthenticatedRequestOnProtectedEndpoint() {
        contextRunner.run(context -> {
            MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(context)
                    .apply(springSecurity())
                    .build();

            mockMvc.perform(get("/api/private")
                            .with(jwt().jwt(builder -> builder.subject("user"))))
                    .andExpect(status().isOk());
        });
    }

    @Test
    void shouldRejectAuthenticatedRequestOnReaderProtectedEndpoint() {
        contextRunner.run(context -> {
            MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(context)
                    .apply(springSecurity())
                    .build();

            mockMvc.perform(get("/api/reader")
                            .with(jwt().jwt(builder -> builder.subject("user"))))
                    .andExpect(status().isForbidden());
        });
    }

    @Test
    void shouldAcceptReaderAuthenticatedRequestOnReaderProtectedEndpoint() {
        contextRunner.run(context -> {
            MockMvc mockMvc = MockMvcBuilders.webAppContextSetup(context)
                    .apply(springSecurity())
                    .build();

            mockMvc.perform(get("/api/reader")
                            .with(jwt().jwt(builder -> builder.subject("user"))
                                    .authorities(new SimpleGrantedAuthority("ROLE_READER"))))
                    .andExpect(status().isOk());
        });
    }


    @RestController
    static class DummyController {
        @GetMapping("/actuator/info")
        String publicEndpoint() {
            return "ok";
        }

        @GetMapping("/api/private")
        String privateEndpoint() {
            return "secret";
        }

        @GetMapping("/api/reader")
        @PreAuthorize("hasRole('READER')")
        String readerEndpoint() {
            return "reader";
        }
    }
}
