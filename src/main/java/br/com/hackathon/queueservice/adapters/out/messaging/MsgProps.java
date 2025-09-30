package br.com.hackathon.queueservice.adapters.out.messaging;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "hackathon.messaging")
public record MsgProps(
        String appointmentsExchange,
        String rkQueueUpdated,
        String triageExchange,
        String rkTriageDone,
        String queueTriageDone
) {
}




