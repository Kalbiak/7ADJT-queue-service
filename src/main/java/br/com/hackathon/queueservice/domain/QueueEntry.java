package br.com.hackathon.queueservice.domain;

import lombok.*;

import java.time.OffsetDateTime;

@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class QueueEntry {
    private Long id;
    private String cpf;
    private RiskLevel risk;
    private QueueStatus status;
    private OffsetDateTime enqueuedAt;
    private OffsetDateTime lastUpdatedAt;
}
