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

class RescheduleUseCaseImplTest {

    @Test
    void reschedule_shouldUpdateTimes_andPublishQueueUpdated() {
        var repo = mock(QueueRepository.class);
        var pub = mock(QueueEventPublisher.class);

        var now = OffsetDateTime.parse("2025-01-01T10:00:00Z");
        var current = QueueEntry.builder().id(1L).cpf("C").risk(RiskLevel.BAIXO)
                .status(QueueStatus.WAITING).enqueuedAt(now.minusMinutes(30)).lastUpdatedAt(now).build();

        when(repo.findActiveByCpf("C")).thenReturn(Optional.of(current));
        when(repo.findAllActiveOrdered()).thenReturn(List.of(current));
        when(repo.save(any())).thenAnswer(inv -> inv.getArgument(0));

        var uc = new RescheduleUseCaseImpl(repo, pub);
        var view = uc.reschedule("C");

        assertThat(view.position()).isEqualTo(1);
        verify(repo).save(argThat(e -> e.getStatus() == QueueStatus.RESCHEDULED && e.getEnqueuedAt() != null));
        verify(pub).publishQueueUpdated(eq("C"), eq(1), eq(RiskLevel.BAIXO), anyInt(), eq(QueueStatus.WAITING), anyString());
    }

    @Test
    void reschedule_shouldThrow_whenNotFound() {
        var repo = mock(QueueRepository.class);
        var pub = mock(QueueEventPublisher.class);
        when(repo.findActiveByCpf("X")).thenReturn(Optional.empty());

        var uc = new RescheduleUseCaseImpl(repo, pub);
        assertThatThrownBy(() -> uc.reschedule("X")).isInstanceOf(IllegalStateException.class);
        verifyNoInteractions(pub);
    }
}
