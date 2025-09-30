package br.com.hackathon.queueservice.domain;

import lombok.Builder;

@Builder
public record QueueView(
        String cpf,
        RiskLevel risk,
        int position,
        int etaMinutes,
        QueueStatus status
) {
}
