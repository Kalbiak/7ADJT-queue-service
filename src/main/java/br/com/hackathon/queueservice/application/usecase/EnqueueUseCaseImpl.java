package br.com.hackathon.queueservice.application.usecase;

import br.com.hackathon.queueservice.application.port.in.EnqueueUseCase;
import br.com.hackathon.queueservice.application.port.out.QueueRepository;
import br.com.hackathon.queueservice.domain.QueueEntry;
import br.com.hackathon.queueservice.domain.QueueStatus;
import br.com.hackathon.queueservice.domain.RiskLevel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;

@Service
@RequiredArgsConstructor
public class EnqueueUseCaseImpl implements EnqueueUseCase {

    private final QueueRepository repo;

    @Override
    public void enqueue(String cpf, RiskLevel risk) {
        var entry = QueueEntry.builder()
                .cpf(cpf)
                .risk(risk)
                .status(QueueStatus.WAITING)
                .enqueuedAt(OffsetDateTime.now())
                .lastUpdatedAt(OffsetDateTime.now())
                .build();
        repo.save(entry);
    }
}
