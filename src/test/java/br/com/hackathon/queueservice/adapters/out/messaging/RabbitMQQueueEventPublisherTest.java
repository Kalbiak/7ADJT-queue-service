package br.com.hackathon.queueservice.adapters.out.messaging;

import br.com.hackathon.queueservice.domain.QueueStatus;
import br.com.hackathon.queueservice.domain.RiskLevel;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class RabbitMQQueueEventPublisherTest {

    @Test
    void publishQueueUpdated_shouldSendToExchangeWithRoutingKeyAndPayload() {
        var tpl = mock(RabbitTemplate.class);
        var props = new MsgProps("appointments.exchange", "queue.updated", "triage.exchange", "triage.completed", "triage.completed.queue");
        var pub = new RabbitMQQueueEventPublisher(tpl, props);

        pub.publishQueueUpdated("123", 5, RiskLevel.MEDIO, 20, QueueStatus.WAITING, "corr1");

        ArgumentCaptor<Object> payload = ArgumentCaptor.forClass(Object.class);
        verify(tpl).convertAndSend(eq("appointments.exchange"), eq("queue.updated"), payload.capture());
        assertThat(payload.getValue()).isInstanceOf(RabbitMQQueueEventPublisher.QueueUpdatedEvent.class);

        var evt = (RabbitMQQueueEventPublisher.QueueUpdatedEvent) payload.getValue();
        assertThat(evt.cpf()).isEqualTo("123");
        assertThat(evt.position()).isEqualTo(5);
        assertThat(evt.risk()).isEqualTo(RiskLevel.MEDIO);
        assertThat(evt.status()).isEqualTo(QueueStatus.WAITING);
        assertThat(evt.correlationId()).isEqualTo("corr1");
        assertThat(evt.updatedAt()).isNotNull();
    }
}
