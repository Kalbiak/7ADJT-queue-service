package br.com.hackathon.queueservice.adapters.in.messaging;

import br.com.hackathon.queueservice.application.port.in.EnqueueUseCase;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class TriageCompletedListenerTest {

    @Test
    void onMessage_shouldEnqueue_whenRiskValid() {
        var uc = mock(EnqueueUseCase.class);
        var l = new TriageCompletedListener(uc);
        var evt = new TriageCompletedListener.TriageCompletedEvent(
                "123", "medio", "dor", "2025-01-01T00:00:00Z"
        );

        l.onMessage(evt);

        verify(uc).enqueue(eq("123"), eq(br.com.hackathon.queueservice.domain.RiskLevel.MEDIO));
    }

    @Test
    void onMessage_shouldSwallowAndLog_whenRiskInvalid() {
        var uc = mock(EnqueueUseCase.class);
        var l = new TriageCompletedListener(uc);
        var evt = new TriageCompletedListener.TriageCompletedEvent(
                "123", "desconhecido", "dor", "2025-01-01T00:00:00Z"
        );

        // não lança exceção
        l.onMessage(evt);

        verifyNoInteractions(uc);
    }
}
