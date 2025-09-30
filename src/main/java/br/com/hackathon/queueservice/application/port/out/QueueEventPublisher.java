package br.com.hackathon.queueservice.application.port.out;

import br.com.hackathon.queueservice.domain.QueueStatus;
import br.com.hackathon.queueservice.domain.RiskLevel;

public interface QueueEventPublisher {
    void publishQueueUpdated(String cpf, int position, RiskLevel risk, int etaMinutes, QueueStatus status, String correlationId);
}
