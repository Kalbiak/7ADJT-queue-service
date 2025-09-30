package br.com.hackathon.queueservice.adapters.in.web.dto;

import br.com.hackathon.queueservice.domain.QueueStatus;
import br.com.hackathon.queueservice.domain.RiskLevel;

public record QueuePositionResponseDTO(
        String cpf,
        RiskLevel risk,
        int position,
        int etaMinutes,
        QueueStatus status
) {
}
