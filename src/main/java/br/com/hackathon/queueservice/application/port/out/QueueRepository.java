package br.com.hackathon.queueservice.application.port.out;

import br.com.hackathon.queueservice.domain.QueueEntry;
import br.com.hackathon.queueservice.domain.RiskLevel;

import java.util.List;
import java.util.Optional;

public interface QueueRepository {
    QueueEntry save(QueueEntry entry);

    Optional<QueueEntry> findActiveByCpf(String cpf);

    List<QueueEntry> findActiveByRiskOrdered(RiskLevel risk);

    List<QueueEntry> findAllActiveOrdered(); // ordenado por prioridade final (ALTO, MEDIO, BAIXO, FIFO)
}
