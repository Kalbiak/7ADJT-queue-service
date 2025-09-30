// queue-service -> application/usecase/RescheduleUseCaseImpl.java
package br.com.hackathon.queueservice.application.usecase;

import br.com.hackathon.queueservice.application.port.in.RescheduleUseCase;
import br.com.hackathon.queueservice.application.port.out.QueueEventPublisher;
import br.com.hackathon.queueservice.application.port.out.QueueRepository;
import br.com.hackathon.queueservice.domain.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RescheduleUseCaseImpl implements RescheduleUseCase {

    private final QueueRepository repository;
    private final QueueEventPublisher publisher;

    @Override
    public QueueView reschedule(String cpf) {
        var entry = repository.findActiveByCpf(cpf)
                .orElseThrow(() -> new IllegalStateException("Paciente não está na fila"));

        var updated = QueueEntry.builder()
                .id(entry.getId())
                .cpf(entry.getCpf())
                .risk(entry.getRisk())
                .status(QueueStatus.RESCHEDULED)
                .enqueuedAt(OffsetDateTime.now())
                .lastUpdatedAt(OffsetDateTime.now())
                .build();

        repository.save(updated);

        var view = new GetPositionUseCaseImpl(repository).getPosition(cpf);

        // publica evento para notificação
        var corr = UUID.randomUUID().toString();
        publisher.publishQueueUpdated(
                view.cpf(), view.position(), view.risk(), view.etaMinutes(), view.status(), corr
        );

        return view;
    }
}
