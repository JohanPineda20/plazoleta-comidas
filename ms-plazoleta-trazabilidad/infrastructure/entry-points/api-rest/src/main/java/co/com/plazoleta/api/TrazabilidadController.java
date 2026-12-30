package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.request.RegistrarTrazabilidadRequest;
import co.com.plazoleta.usecase.trazabilidad.RegistrarTrazabilidadUseCase;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Trazabilidad", description = "Operaciones relacionadas con la gestión de pedidos")
@RestController
@RequestMapping(value = "/v1/trazabilidad", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class TrazabilidadController {

    private final RegistrarTrazabilidadUseCase registrarTrazabilidadUseCase;

    @Hidden
    @PreAuthorize("hasAnyAuthority('Empleado', 'Cliente')")
    @PostMapping
    public ResponseEntity<Void> registrarTrazabilidad(@Valid @RequestBody RegistrarTrazabilidadRequest registrarTrazabilidadRequest) {
        registrarTrazabilidadUseCase.execute(registrarTrazabilidadRequest.convertirADominio());
        return ResponseEntity.noContent().build();
    }
}