package br.com.hackathon.queueservice.domain;

import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class DomainModelsTest {

    @Test
    void queueEntry_builderAndGetters() {
        var now = OffsetDateTime.parse("2025-01-01T00:00:00Z");
        var e = QueueEntry.builder()
                .id(1L).cpf("123").risk(RiskLevel.MEDIO).status(QueueStatus.WAITING)
                .enqueuedAt(now).lastUpdatedAt(now).build();

        assertThat(e.getId()).isEqualTo(1L);
        assertThat(e.getCpf()).isEqualTo("123");
        assertThat(e.getRisk()).isEqualTo(RiskLevel.MEDIO);
        assertThat(e.getStatus()).isEqualTo(QueueStatus.WAITING);
        assertThat(e.getEnqueuedAt()).isEqualTo(now);
        assertThat(e.getLastUpdatedAt()).isEqualTo(now);
    }

    @Test
    void queueView_builder() {
        var v = QueueView.builder()
                .cpf("1").risk(RiskLevel.ALTO).position(3).etaMinutes(12).status(QueueStatus.CALLED)
                .build();
        assertThat(v.cpf()).isEqualTo("1");
        assertThat(v.status()).isEqualTo(QueueStatus.CALLED);
    }
}
