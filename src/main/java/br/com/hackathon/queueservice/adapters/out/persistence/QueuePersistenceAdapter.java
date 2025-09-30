package br.com.hackathon.queueservice.adapters.out.persistence;

import br.com.hackathon.queueservice.adapters.out.persistence.entity.QueueEntryEntity;
import br.com.hackathon.queueservice.adapters.out.persistence.repo.SpringDataQueueRepository;
import br.com.hackathon.queueservice.application.port.out.QueueRepository;
import br.com.hackathon.queueservice.domain.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class QueuePersistenceAdapter implements QueueRepository {

    private static final List<QueueStatus> ACTIVE = Arrays.asList(
            QueueStatus.WAITING, QueueStatus.CONFIRMED, QueueStatus.RESCHEDULED, QueueStatus.CALLED
    );

    private final SpringDataQueueRepository jpa;

    @Override
    public QueueEntry save(QueueEntry e) {
        var entity = QueueEntryEntity.builder()
                .id(e.getId())
                .cpf(e.getCpf())
                .risk(e.getRisk())
                .status(e.getStatus())
                .enqueuedAt(e.getEnqueuedAt())
                .lastUpdatedAt(e.getLastUpdatedAt())
                .build();
        var saved = jpa.save(entity);
        return QueueEntry.builder()
                .id(saved.getId())
                .cpf(saved.getCpf())
                .risk(saved.getRisk())
                .status(saved.getStatus())
                .enqueuedAt(saved.getEnqueuedAt())
                .lastUpdatedAt(saved.getLastUpdatedAt())
                .build();
    }

    @Override
    public Optional<QueueEntry> findActiveByCpf(String cpf) {
        return jpa.findFirstByCpfAndStatusInOrderByEnqueuedAtAsc(cpf, ACTIVE)
                .map(s -> QueueEntry.builder()
                        .id(s.getId())
                        .cpf(s.getCpf())
                        .risk(s.getRisk())
                        .status(s.getStatus())
                        .enqueuedAt(s.getEnqueuedAt())
                        .lastUpdatedAt(s.getLastUpdatedAt())
                        .build());
    }

    @Override
    public List<QueueEntry> findActiveByRiskOrdered(RiskLevel risk) {
        return jpa.findByRiskAndStatusInOrderByEnqueuedAtAsc(risk, ACTIVE).stream()
                .map(s -> QueueEntry.builder()
                        .id(s.getId())
                        .cpf(s.getCpf())
                        .risk(s.getRisk())
                        .status(s.getStatus())
                        .enqueuedAt(s.getEnqueuedAt())
                        .lastUpdatedAt(s.getLastUpdatedAt())
                        .build())
                .toList();
    }

    @Override
    public List<QueueEntry> findAllActiveOrdered() {
        return jpa.findByStatusInOrderByRiskDescEnqueuedAtAsc(ACTIVE).stream()
                .map(s -> QueueEntry.builder()
                        .id(s.getId())
                        .cpf(s.getCpf())
                        .risk(s.getRisk())
                        .status(s.getStatus())
                        .enqueuedAt(s.getEnqueuedAt())
                        .lastUpdatedAt(s.getLastUpdatedAt())
                        .build())
                .toList();
    }
}
