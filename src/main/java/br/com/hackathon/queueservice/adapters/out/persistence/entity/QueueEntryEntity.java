package br.com.hackathon.queueservice.adapters.out.persistence.entity;

import br.com.hackathon.queueservice.domain.QueueStatus;
import br.com.hackathon.queueservice.domain.RiskLevel;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "queue_entries",
        indexes = {
                @Index(name = "idx_queue_active_order", columnList = "status,risk,enqueued_at")
        })
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class QueueEntryEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 32)
    private String cpf;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 10)
    private RiskLevel risk;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 12)
    private QueueStatus status;

    @Column(name = "enqueued_at", nullable = false)
    private OffsetDateTime enqueuedAt;

    @Column(name = "last_updated_at", nullable = false)
    private OffsetDateTime lastUpdatedAt;
}
