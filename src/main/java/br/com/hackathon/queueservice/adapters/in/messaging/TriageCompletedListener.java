package br.com.hackathon.queueservice.adapters.in.messaging;

import br.com.hackathon.queueservice.application.port.in.EnqueueUseCase;
import br.com.hackathon.queueservice.domain.RiskLevel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
public class TriageCompletedListener {

    private final EnqueueUseCase enqueueUC;

    public record TriageCompletedEvent(String cpf, String risk, String symptoms, String createdAt) {
    }

    @RabbitListener(queues = "triage.completed.queue")
    public void onMessage(TriageCompletedEvent evt) {
        try {
            var riskEnum = RiskLevel.valueOf(evt.risk().toUpperCase());
            log.debug("received triage.completed cpf={} risk={} symptoms={}", evt.cpf(), riskEnum, evt.symptoms());
            enqueueUC.enqueue(evt.cpf(), riskEnum);
        } catch (IllegalArgumentException ex) {
            log.error("invalid risk '{}' for cpf={} - discarding message", evt.risk(), evt.cpf(), ex);
        }
    }
}
