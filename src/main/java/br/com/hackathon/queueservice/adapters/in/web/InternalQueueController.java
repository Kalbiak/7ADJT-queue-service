package br.com.hackathon.queueservice.adapters.in.web;

import br.com.hackathon.queueservice.application.port.in.EnqueueUseCase;
import br.com.hackathon.queueservice.domain.RiskLevel;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/internal")
@RequiredArgsConstructor
public class InternalQueueController {

    private final EnqueueUseCase enqueueUC;

    @PostMapping("/enqueue")
    public void enqueue(@RequestBody EnqueueRequest body) {
        enqueueUC.enqueue(body.cpf(), body.risk());
    }

    public record EnqueueRequest(String cpf, RiskLevel risk) {
    }
}
