package br.com.hackathon.queueservice.application.usecase;

import br.com.hackathon.queueservice.application.port.out.QueueRepository;
import br.com.hackathon.queueservice.domain.*;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class EnqueueUseCaseImplTest {

    @Test
    void shouldSaveWaitingEntryWithTimestamps() {
        var repo = mock(QueueRepository.class);
        var uc = new EnqueueUseCaseImpl(repo);

        uc.enqueue("123", RiskLevel.ALTO);

        ArgumentCaptor<QueueEntry> cap = ArgumentCaptor.forClass(QueueEntry.class);
        verify(repo).save(cap.capture());

        var saved = cap.getValue();
        assertThat(saved.getCpf()).isEqualTo("123");
        assertThat(saved.getStatus()).isEqualTo(QueueStatus.WAITING);
        assertThat(saved.getEnqueuedAt()).isNotNull();
        assertThat(saved.getLastUpdatedAt()).isNotNull();
    }
}
