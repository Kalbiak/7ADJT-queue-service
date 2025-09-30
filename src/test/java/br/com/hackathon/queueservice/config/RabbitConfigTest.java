package br.com.hackathon.queueservice.config;

import br.com.hackathon.queueservice.adapters.out.messaging.MsgProps;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.amqp.core.TopicExchange;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.test.util.ReflectionTestUtils;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class RabbitConfigTest {

    @Test
    void shouldCreateExchangesQueuesBindingsAndConverters() {
        var cfg = new RabbitConfig();
        var props = new MsgProps(
                "appointments.exchange", "queue.updated",
                "triage.exchange", "triage.completed", "triage.completed.queue"
        );

        TopicExchange app = cfg.appointmentsExchange(props);
        TopicExchange tri = cfg.triageExchange(props);
        var q = cfg.triageCompletedQueue(props);
        var conv = cfg.jackson2Converter(new ObjectMapper());

        assertThat(app.getName()).isEqualTo("appointments.exchange");
        assertThat(tri.getName()).isEqualTo("triage.exchange");
        assertThat(q.getName()).isEqualTo("triage.completed.queue");
        assertThat(conv).isInstanceOf(Jackson2JsonMessageConverter.class);

        var cf = mock(ConnectionFactory.class);
        RabbitTemplate tpl = cfg.rabbitTemplate(cf, conv);
        assertThat(tpl.getMessageConverter()).isSameAs(conv);

        var lcf = cfg.rabbitListenerContainerFactory(cf, conv);
        var setConverter = ReflectionTestUtils.getField(lcf, "messageConverter");
        assertThat(setConverter).isSameAs(conv);
    }
}
