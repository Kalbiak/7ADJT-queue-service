package br.com.hackathon.queueservice.application.usecase;

import br.com.hackathon.queueservice.application.port.out.QueueEventPublisher;
import br.com.hackathon.queueservice.application.port.out.QueueRepository;
import br.com.hackathon.queueservice.domain.*;
import org.junit.jupiter.api.Test;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.*;
import static org.mockito.Mockito.*;

class ConfirmPresenceUseCaseImplTest {

    @Test
    void confirm_shouldUpdateStatus_andPublishQueueUpdated() {
        var repo = mock(QueueRepository.class);
        var pub = mock(QueueEventPublisher.class);

        var now = OffsetDateTime.parse("2025-01-01T10:00:00Z");
        var current = QueueEntry.builder().id(1L).cpf("C").risk(RiskLevel.MEDIO)
                .status(QueueStatus.WAITING).enqueuedAt(now).lastUpdatedAt(now).build();

        when(repo.findActiveByCpf("C")).thenReturn(Optional.of(current));
        when(repo.findAllActiveOrdered()).thenReturn(List.of(
                QueueEntry.builder().cpf("A").risk(RiskLevel.ALTO).status(QueueStatus.WAITING).enqueuedAt(now).lastUpdatedAt(now).build(),
                current
        ));
        when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        var uc = new ConfirmPresenceUseCaseImpl(repo, pub);
        var view = uc.confirm("C");

        assertThat(view.status()).isEqualTo(QueueStatus.WAITING);
        verify(repo).save(argThat(e -> e.getStatus() == QueueStatus.CONFIRMED));
        verify(pub).publishQueueUpdated(eq("C"), eq(2), eq(RiskLevel.MEDIO), anyInt(), eq(QueueStatus.WAITING), anyString());
    }

    @Test
    void confirm_shouldThrow_whenNotFound() {
        var repo = mock(QueueRepository.class);
        var pub = mock(QueueEventPublisher.class);
        when(repo.findActiveByCpf("X")).thenReturn(Optional.empty());

        var uc = new ConfirmPresenceUseCaseImpl(repo, pub);
        assertThatThrownBy(() -> uc.confirm("X")).isInstanceOf(IllegalStateException.class);
        verifyNoInteractions(pub);
    }
}
