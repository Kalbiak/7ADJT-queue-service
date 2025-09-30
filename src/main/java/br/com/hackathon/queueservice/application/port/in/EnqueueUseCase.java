package br.com.hackathon.queueservice.application.port.in;

import br.com.hackathon.queueservice.domain.RiskLevel;

public interface EnqueueUseCase {
    void enqueue(String cpf, RiskLevel risk);
}
