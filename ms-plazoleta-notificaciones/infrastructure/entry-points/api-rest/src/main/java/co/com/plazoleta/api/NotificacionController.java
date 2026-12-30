package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.request.EnviarNotificacionRequest;
import co.com.plazoleta.usecase.notificacion.EnviarNotificacionUseCase;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Notificaciones", description = "Operaciones relacionadas con la gestión de notificaciones")
@RestController
@RequestMapping(value = "/v1/notificaciones", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class NotificacionController {

    private final EnviarNotificacionUseCase enviarNotificacionUseCase;

    @Hidden
    @PreAuthorize("hasAnyAuthority('Empleado', 'Cliente')")
    @PostMapping
    public ResponseEntity<Void> enviarNotificacion(@RequestBody @Valid EnviarNotificacionRequest enviarNotificacionRequest) {
        enviarNotificacionUseCase.execute(enviarNotificacionRequest.mapearADominio());
        return ResponseEntity.noContent()
                .build();
    }
}