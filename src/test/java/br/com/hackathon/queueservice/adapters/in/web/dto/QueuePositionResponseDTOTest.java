package br.com.hackathon.queueservice.adapters.in.web.dto;

import br.com.hackathon.queueservice.domain.QueueStatus;
import br.com.hackathon.queueservice.domain.RiskLevel;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class QueuePositionResponseDTOTest {

    @Test
    void shouldExposeFields() {
        var dto = new QueuePositionResponseDTO("1", RiskLevel.ALTO, 2, 5, QueueStatus.WAITING);
        assertThat(dto.cpf()).isEqualTo("1");
        assertThat(dto.risk()).isEqualTo(RiskLevel.ALTO);
        assertThat(dto.position()).isEqualTo(2);
        assertThat(dto.etaMinutes()).isEqualTo(5);
        assertThat(dto.status()).isEqualTo(QueueStatus.WAITING);
    }
}
