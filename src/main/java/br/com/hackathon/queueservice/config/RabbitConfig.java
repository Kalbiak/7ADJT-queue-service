package br.com.hackathon.queueservice.config;

import br.com.hackathon.queueservice.adapters.out.messaging.MsgProps;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.annotation.EnableRabbit;
import org.springframework.amqp.rabbit.config.SimpleRabbitListenerContainerFactory;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableRabbit
@EnableConfigurationProperties(MsgProps.class)
public class RabbitConfig {

    @Bean
    TopicExchange appointmentsExchange(MsgProps p) {
        return new TopicExchange(p.appointmentsExchange(), true, false);
    }

    @Bean
    TopicExchange triageExchange(MsgProps p) {
        return new TopicExchange(p.triageExchange(), true, false);
    }

    @Bean
    Queue triageCompletedQueue(MsgProps p) {
        return QueueBuilder.durable(p.queueTriageDone()).build();
    }

    @Bean
    Binding triageBinding(Queue triageCompletedQueue, TopicExchange triageExchange, MsgProps p) {
        return BindingBuilder.bind(triageCompletedQueue).to(triageExchange).with(p.rkTriageDone());
    }

    @Bean
    public Jackson2JsonMessageConverter jackson2Converter(ObjectMapper mapper) {
        return new Jackson2JsonMessageConverter(mapper);
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory cf, Jackson2JsonMessageConverter conv) {
        var tpl = new RabbitTemplate(cf);
        tpl.setMessageConverter(conv);
        return tpl;
    }

    @Bean
    public SimpleRabbitListenerContainerFactory rabbitListenerContainerFactory(
            ConnectionFactory connectionFactory,
            Jackson2JsonMessageConverter converter) {
        var factory = new SimpleRabbitListenerContainerFactory();
        factory.setConnectionFactory(connectionFactory);
        factory.setMessageConverter(converter);
        factory.setDefaultRequeueRejected(false);
        return factory;
    }
}
