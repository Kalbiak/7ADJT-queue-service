package br.com.hackathon.queueservice.adapters.in.web;

import br.com.hackathon.queueservice.adapters.in.web.dto.QueuePositionResponseDTO;
import br.com.hackathon.queueservice.adapters.in.web.response.ApiResponse;
import br.com.hackathon.queueservice.application.port.in.ConfirmPresenceUseCase;
import br.com.hackathon.queueservice.application.port.in.GetPositionUseCase;
import br.com.hackathon.queueservice.application.port.in.RescheduleUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/queue")
@RequiredArgsConstructor
@Tag(name = "Queue", description = "Fila virtual: posição, confirmação e remarcação")
public class QueueController {

    private final GetPositionUseCase getUC;
    private final ConfirmPresenceUseCase confirmUC;
    private final RescheduleUseCase rescheduleUC;

    @Operation(summary = "Posição na fila por CPF")
    @GetMapping("/position/{cpf}")
    public ResponseEntity<ApiResponse<QueuePositionResponseDTO>> position(@PathVariable String cpf) {
        var view = getUC.getPosition(cpf);
        var dto = new QueuePositionResponseDTO(view.cpf(), view.risk(), view.position(), view.etaMinutes(), view.status());
        return ResponseEntity.ok(new ApiResponse<>("OK", dto));
    }

    @Operation(summary = "Confirmar presença")
    @PostMapping("/confirm/{cpf}")
    public ResponseEntity<ApiResponse<QueuePositionResponseDTO>> confirm(@PathVariable String cpf) {
        var view = confirmUC.confirm(cpf);
        var dto = new QueuePositionResponseDTO(view.cpf(), view.risk(), view.position(), view.etaMinutes(), view.status());
        return ResponseEntity.ok(new ApiResponse<>("Presença confirmada", dto));
    }

    @Operation(summary = "Remarcar")
    @PostMapping("/reschedule/{cpf}")
    public ResponseEntity<ApiResponse<QueuePositionResponseDTO>> reschedule(@PathVariable String cpf) {
        var view = rescheduleUC.reschedule(cpf);
        var dto = new QueuePositionResponseDTO(view.cpf(), view.risk(), view.position(), view.etaMinutes(), view.status());
        return ResponseEntity.ok(new ApiResponse<>("Remarcação registrada", dto));
    }
}
