package br.com.hackathon.queueservice.application.usecase;

import br.com.hackathon.queueservice.application.port.out.QueueRepository;
import br.com.hackathon.queueservice.domain.*;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class GetPositionUseCaseImplTest {

    @Test
    void shouldCalculatePositionAndEta_byRiskWeightThenFifo() {
        var repo = mock(QueueRepository.class);
        var now = OffsetDateTime.parse("2025-01-01T10:00:00Z");

        var target = QueueEntry.builder().id(3L).cpf("C").risk(RiskLevel.MEDIO).status(QueueStatus.WAITING).enqueuedAt(now.plusMinutes(3)).lastUpdatedAt(now).build();

        when(repo.findActiveByCpf("C")).thenReturn(Optional.of(target));

        var all = List.of(
                QueueEntry.builder().cpf("A").risk(RiskLevel.BAIXO).status(QueueStatus.WAITING).enqueuedAt(now).lastUpdatedAt(now).build(),
                QueueEntry.builder().cpf("B").risk(RiskLevel.MEDIO).status(QueueStatus.WAITING).enqueuedAt(now.plusMinutes(1)).lastUpdatedAt(now).build(),
                target,
                QueueEntry.builder().cpf("D").risk(RiskLevel.ALTO).status(QueueStatus.WAITING).enqueuedAt(now.plusMinutes(2)).lastUpdatedAt(now).build()
        );
        when(repo.findAllActiveOrdered()).thenReturn(all);

        var uc = new GetPositionUseCaseImpl(repo);
        var view = uc.getPosition("C");

        // ordem por peso: ALTO(D), MEDIO(B,C), BAIXO(A) e FIFO dentro do mesmo risco
        // Antes de "C" entram D (10min) e B (15min) = 25min
        assertThat(view.position()).isEqualTo(3);
        assertThat(view.etaMinutes()).isEqualTo(25);
        assertThat(view.risk()).isEqualTo(RiskLevel.MEDIO);
    }

    @Test
    void shouldThrowWhenCpfNotInQueue() {
        var repo = mock(QueueRepository.class);
        when(repo.findActiveByCpf("X")).thenReturn(Optional.empty());

        var uc = new GetPositionUseCaseImpl(repo);
        assertThatThrownBy(() -> uc.getPosition("X"))
                .isInstanceOf(IllegalStateException.class)
                .hasMessageContaining("Paciente não está na fila");
    }

    @Test
    void shouldReturnFirstAndZeroEta_whenAllActiveListIsEmpty() {
        QueueRepository repo = mock(QueueRepository.class);
        OffsetDateTime now = OffsetDateTime.parse("2025-01-01T10:00:00Z");

        QueueEntry target = QueueEntry.builder()
                .id(99L)
                .cpf("EMPTY")
                .risk(RiskLevel.MEDIO)
                .status(QueueStatus.WAITING)
                .enqueuedAt(now)
                .lastUpdatedAt(now)
                .build();

        when(repo.findActiveByCpf("EMPTY")).thenReturn(Optional.of(target));
        when(repo.findAllActiveOrdered()).thenReturn(List.of());

        GetPositionUseCaseImpl uc = new GetPositionUseCaseImpl(repo);
        var view = uc.getPosition("EMPTY");

        assertThat(view.position()).isEqualTo(1);
        assertThat(view.etaMinutes()).isZero();
        assertThat(view.risk()).isEqualTo(RiskLevel.MEDIO);
        assertThat(view.status()).isEqualTo(QueueStatus.WAITING);
    }

}
