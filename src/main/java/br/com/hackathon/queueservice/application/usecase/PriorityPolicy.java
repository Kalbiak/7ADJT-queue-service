package br.com.hackathon.queueservice.application.usecase;

import br.com.hackathon.queueservice.domain.RiskLevel;

public final class PriorityPolicy {
    private PriorityPolicy() {
    }

    // minutos médios por atendimento por nível de risco
    public static int avgMinutesPerPatient(RiskLevel risk) {
        return switch (risk) {
            case ALTO -> 10;
            case MEDIO -> 15;
            case BAIXO -> 20;
        };
    }

    // peso de prioridade (maior = mais prioritário)
    public static int weight(RiskLevel risk) {
        return switch (risk) {
            case ALTO -> 3;
            case MEDIO -> 2;
            default -> 1;
        };
    }
}
