package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.request.EnviarNotificacionRequest;
import co.com.plazoleta.usecase.notificacion.EnviarNotificacionUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Notificaciones", description = "Operaciones relacionadas con la gestión de notificaciones")
@RestController
@RequestMapping(value = "/v1/notificaciones", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class NotificacionController {

    private final EnviarNotificacionUseCase enviarNotificacionUseCase;

    @SecurityRequirements
    @Operation(
            summary = "Enviar notificación",
            description = "Envía una notificación a un telefono en específico",
            operationId = "enviarNotificacion"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Notificación enviada exitosamente"
    )
    @ApiResponse(
            responseCode = "401",
            description = "Necesita permisos para enviar una notificación",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "422",
            description = "Campos inválidos en la solicitud",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PostMapping
    public ResponseEntity<Void> enviarNotificacion(@RequestBody @Valid EnviarNotificacionRequest enviarNotificacionRequest) {
        enviarNotificacionUseCase.execute(enviarNotificacionRequest.mapearADominio());
        return ResponseEntity.noContent()
                .build();
    }
}