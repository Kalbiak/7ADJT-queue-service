package br.com.hackathon.queueservice.adapters.in.web;

import br.com.hackathon.queueservice.adapters.in.web.dto.QueuePositionResponseDTO;
import br.com.hackathon.queueservice.adapters.in.web.response.ApiResponse;
import br.com.hackathon.queueservice.application.port.in.ConfirmPresenceUseCase;
import br.com.hackathon.queueservice.application.port.in.GetPositionUseCase;
import br.com.hackathon.queueservice.application.port.in.RescheduleUseCase;
import br.com.hackathon.queueservice.domain.*;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;

class QueueControllerTest {

    @Test
    void position_shouldReturnApiResponse() {
        var get = mock(GetPositionUseCase.class);
        var confirm = mock(ConfirmPresenceUseCase.class);
        var res = mock(RescheduleUseCase.class);

        var view = QueueView.builder()
                .cpf("1").risk(RiskLevel.ALTO).position(2).etaMinutes(5).status(QueueStatus.WAITING).build();
        when(get.getPosition("1")).thenReturn(view);

        var ctrl = new QueueController(get, confirm, res);
        var resp = ctrl.position("1");

        assertThat(resp.getBody()).isInstanceOf(ApiResponse.class);
        QueuePositionResponseDTO dto = resp.getBody().data();
        assertThat(dto.cpf()).isEqualTo("1");
        verify(get).getPosition("1");
    }

    @Test
    void confirm_shouldReturnApiResponse() {
        var get = mock(GetPositionUseCase.class);
        var confirm = mock(ConfirmPresenceUseCase.class);
        var res = mock(RescheduleUseCase.class);

        var view = QueueView.builder().cpf("1").risk(RiskLevel.MEDIO).position(1)
                .etaMinutes(0).status(QueueStatus.CONFIRMED).build();
        when(confirm.confirm("1")).thenReturn(view);

        var ctrl = new QueueController(get, confirm, res);
        var resp = ctrl.confirm("1");

        assertThat(resp.getBody().data().status()).isEqualTo(QueueStatus.CONFIRMED);
        verify(confirm).confirm("1");
    }

    @Test
    void reschedule_shouldReturnApiResponse() {
        var get = mock(GetPositionUseCase.class);
        var confirm = mock(ConfirmPresenceUseCase.class);
        var res = mock(RescheduleUseCase.class);

        var view = QueueView.builder().cpf("1").risk(RiskLevel.BAIXO).position(3)
                .etaMinutes(40).status(QueueStatus.RESCHEDULED).build();
        when(res.reschedule("1")).thenReturn(view);

        var ctrl = new QueueController(get, confirm, res);
        var resp = ctrl.reschedule("1");

        assertThat(resp.getBody().data().status()).isEqualTo(QueueStatus.RESCHEDULED);
        verify(res).reschedule("1");
    }
}
