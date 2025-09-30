package br.com.hackathon.queueservice.adapters.out.messaging;

import br.com.hackathon.queueservice.application.port.out.QueueEventPublisher;
import br.com.hackathon.queueservice.domain.QueueStatus;
import br.com.hackathon.queueservice.domain.RiskLevel;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;

@Slf4j
@Component
@RequiredArgsConstructor
public class RabbitMQQueueEventPublisher implements QueueEventPublisher {

    private final RabbitTemplate template;
    private final MsgProps props;

    public record QueueUpdatedEvent(
            String cpf, int position, RiskLevel risk,
            int etaMinutes, QueueStatus status,
            String correlationId, OffsetDateTime updatedAt
    ) {}

    @Override
    public void publishQueueUpdated(String cpf, int position, RiskLevel risk, int etaMinutes,
                                    QueueStatus status, String correlationId) {
        var payload = new QueueUpdatedEvent(
                cpf, position, risk, etaMinutes, status, correlationId, OffsetDateTime.now()
        );
        template.convertAndSend(
                props.appointmentsExchange(),
                props.rkQueueUpdated(),
                payload
        );
        log.info("published queue.updated cpf={} pos={} risk={} status={} corr={}",
                cpf, position, risk, status, correlationId);
    }
}
