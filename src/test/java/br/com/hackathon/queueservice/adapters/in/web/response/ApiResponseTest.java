package br.com.hackathon.queueservice.adapters.in.web.response;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class ApiResponseTest {
    @Test
    void shouldExposeMessageAndData() {
        var r = new ApiResponse<>("OK", 123);
        assertThat(r.message()).isEqualTo("OK");
        assertThat(r.data()).isEqualTo(123);
    }
}
