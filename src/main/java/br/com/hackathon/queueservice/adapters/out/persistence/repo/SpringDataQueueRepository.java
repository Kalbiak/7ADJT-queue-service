package br.com.hackathon.queueservice.adapters.out.persistence.repo;

import br.com.hackathon.queueservice.adapters.out.persistence.entity.QueueEntryEntity;
import br.com.hackathon.queueservice.domain.QueueStatus;
import br.com.hackathon.queueservice.domain.RiskLevel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SpringDataQueueRepository extends JpaRepository<QueueEntryEntity, Long> {
    Optional<QueueEntryEntity> findFirstByCpfAndStatusInOrderByEnqueuedAtAsc(String cpf, List<QueueStatus> active);

    List<QueueEntryEntity> findByStatusInOrderByRiskDescEnqueuedAtAsc(List<QueueStatus> active);

    List<QueueEntryEntity> findByRiskAndStatusInOrderByEnqueuedAtAsc(RiskLevel risk, List<QueueStatus> active);
}
