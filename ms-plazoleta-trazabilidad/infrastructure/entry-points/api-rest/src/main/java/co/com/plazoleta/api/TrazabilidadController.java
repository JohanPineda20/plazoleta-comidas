package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.request.RegistrarTrazabilidadRequest;
import co.com.plazoleta.api.dto.response.HttpResponse;
import co.com.plazoleta.model.trazabilidad.Trazabilidad;
import co.com.plazoleta.usecase.trazabilidad.ObtenerTrazabilidadPorClienteUseCase;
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

import java.util.List;

@Tag(name = "Trazabilidad", description = "Operaciones relacionadas con la gestión de pedidos")
@RestController
@RequestMapping(value = "/v1/trazabilidad", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class TrazabilidadController {

    private final RegistrarTrazabilidadUseCase registrarTrazabilidadUseCase;
    private final ObtenerTrazabilidadPorClienteUseCase obtenerTrazabilidadesPorClienteUseCase;

    @Operation(
            summary = "Obtener trazabilidades por cliente",
            description = "Recupera la información de trazabilidades por cliente.",
            operationId = "obtenerTrazabilidadesPorCliente"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Trazabilidades encontradas exitosamente"
    )
    @ApiResponse(
            responseCode = "401",
            description = "Necesita autenticación para acceder a este recurso",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "403",
            description = "No tiene permisos para acceder a este recurso",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Cliente')")
    @GetMapping
    public ResponseEntity<HttpResponse<List<Trazabilidad>>> obtenerTrazabilidad() {
        List<Trazabilidad> trazabilidades = obtenerTrazabilidadesPorClienteUseCase.execute();
        return ResponseEntity.ok(HttpResponse.exitoso(trazabilidades));
    }

    @Hidden
    @PreAuthorize("hasAnyAuthority('Empleado', 'Cliente')")
    @PostMapping
    public ResponseEntity<Void> registrarTrazabilidad(@Valid @RequestBody RegistrarTrazabilidadRequest registrarTrazabilidadRequest) {
        registrarTrazabilidadUseCase.execute(registrarTrazabilidadRequest.convertirADominio());
        return ResponseEntity.noContent().build();
    }
}