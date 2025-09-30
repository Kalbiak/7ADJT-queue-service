package br.com.hackathon.queueservice.application.usecase;

import br.com.hackathon.queueservice.application.port.in.GetPositionUseCase;
import br.com.hackathon.queueservice.application.port.out.QueueRepository;
import br.com.hackathon.queueservice.domain.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Comparator;

@Service
@RequiredArgsConstructor
public class GetPositionUseCaseImpl implements GetPositionUseCase {

    private final QueueRepository repository;

    @Override
    public QueueView getPosition(String cpf) {
        var entry = repository.findActiveByCpf(cpf)
                .orElseThrow(() -> new IllegalStateException("Paciente não está na fila"));

        var all = new java.util.ArrayList<>(repository.findAllActiveOrdered());

        all.sort(Comparator
                .comparingInt((QueueEntry e) -> PriorityPolicy.weight(e.getRisk())).reversed()
                .thenComparing(QueueEntry::getEnqueuedAt));

        int position = 1;
        int eta = 0;
        for (QueueEntry e : all) {
            if (e.getCpf().equals(cpf)) break;
            eta += PriorityPolicy.avgMinutesPerPatient(e.getRisk());
            position++;
        }

        return QueueView.builder()
                .cpf(entry.getCpf())
                .risk(entry.getRisk())
                .position(position)
                .etaMinutes(eta)
                .status(entry.getStatus())
                .build();
    }
}

