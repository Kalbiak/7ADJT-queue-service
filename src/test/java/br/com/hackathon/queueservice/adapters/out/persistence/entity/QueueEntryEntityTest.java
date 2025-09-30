package br.com.hackathon.queueservice.adapters.out.persistence.entity;

import br.com.hackathon.queueservice.domain.QueueStatus;
import br.com.hackathon.queueservice.domain.RiskLevel;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;

import static org.assertj.core.api.Assertions.assertThat;

class QueueEntryEntityTest {

    @Test
    void builderAndGetters() {
        var e = QueueEntryEntity.builder()
                .id(9L).cpf("x").risk(RiskLevel.BAIXO).status(QueueStatus.RESCHEDULED)
                .enqueuedAt(OffsetDateTime.parse("2025-01-01T00:00:00Z"))
                .lastUpdatedAt(OffsetDateTime.parse("2025-01-01T00:10:00Z"))
                .build();

        assertThat(e.getId()).isEqualTo(9L);
        assertThat(e.getStatus()).isEqualTo(QueueStatus.RESCHEDULED);
    }
}
