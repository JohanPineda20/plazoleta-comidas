package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.request.ActualizarPlatoRequest;
import co.com.plazoleta.api.dto.response.HttpResponse;
import co.com.plazoleta.usecase.plato.ActualizarPlatoUseCase;
import co.com.plazoleta.usecase.plato.CambiarEstadoPlatoUseCase;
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

@Tag(name = "Platos", description = "Operaciones relacionadas con la gestión de platos")
@RestController
@RequestMapping(value = "/v1/platos", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class PlatoController {

    private final ActualizarPlatoUseCase actualizarPlatoUseCase;
    private final CambiarEstadoPlatoUseCase cambiarEstadoPlatoUseCase;

    @Operation(
            summary = "Modificar un plato existente",
            description = "Modifica un plato existente en el sistema validando que el plato pertenezca al propietario que está modificando el plato, tenga algo por cambiar y que no sea modificado concurrentemente",
            operationId = "modificarPlato"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Plato modificado exitosamente sin contenido en la respuesta"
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
            description = "Necesita ser propietario del restaurante para modificar un plato",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Plato no encontrado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "El plato ya ha sido modificado por otro usuario",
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
    @PreAuthorize("hasAuthority('Propietario')")
    @PatchMapping("/{id}")
    public ResponseEntity<Void> modificarPlato(@PathVariable("id") Long id,
                                               @RequestBody @Valid ActualizarPlatoRequest actualizarPlatoRequest) {
        actualizarPlatoUseCase.execute(id, actualizarPlatoRequest.descripcion(), actualizarPlatoRequest.precio());
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Cambiar estado de un plato",
            description = "Cambia el estado de un plato existente en el sistema validando que el plato pertenezca al propietario que está modificando el plato y que no sea modificado concurrentemente",
            operationId = "cambiarEstadoPlato"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Plato modificado exitosamente sin contenido en la respuesta"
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
            description = "Necesita ser propietario del restaurante para modificar un plato",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Plato no encontrado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "El plato ya ha sido modificado por otro usuario o ya existe un plato activo con el mismo nombre y categoria en el restaurante",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Propietario')")
    @PatchMapping("/{id}/estado")
    public ResponseEntity<Void> cambiarEstadoPlato(@PathVariable("id") Long id) {
        cambiarEstadoPlatoUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}