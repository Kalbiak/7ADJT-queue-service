package br.com.hackathon.queueservice.adapters.in.web;

import br.com.hackathon.queueservice.application.port.in.EnqueueUseCase;
import br.com.hackathon.queueservice.domain.RiskLevel;
import org.junit.jupiter.api.Test;

import static org.mockito.Mockito.*;

class InternalQueueControllerTest {

    @Test
    void enqueue_shouldDelegateToUseCase() {
        var uc = mock(EnqueueUseCase.class);
        var ctrl = new InternalQueueController(uc);
        var req = new InternalQueueController.EnqueueRequest("123", RiskLevel.ALTO);

        ctrl.enqueue(req);

        verify(uc).enqueue("123", RiskLevel.ALTO);
    }
}
