package br.com.hackathon.queueservice.config;

import io.swagger.v3.oas.models.OpenAPI;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class OpenApiConfigTest {

    @Test
    void shouldCreateOpenApi() {
        var cfg = new OpenApiConfig();
        OpenAPI api = cfg.apiInfo();
        assertThat(api).isNotNull();
        assertThat(api.getInfo()).isNotNull();
    }
}
