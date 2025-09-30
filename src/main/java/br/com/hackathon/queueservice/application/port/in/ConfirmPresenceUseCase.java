package br.com.hackathon.queueservice.application.port.in;

import br.com.hackathon.queueservice.domain.QueueView;

public interface ConfirmPresenceUseCase {
    QueueView confirm(String cpf);
}
