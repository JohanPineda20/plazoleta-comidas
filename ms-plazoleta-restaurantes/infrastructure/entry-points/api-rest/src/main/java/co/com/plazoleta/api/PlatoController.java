package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.request.ActualizarPlatoRequest;
import co.com.plazoleta.api.dto.response.HttpResponse;
import co.com.plazoleta.api.dto.response.PlatoResponse;
import co.com.plazoleta.usecase.plato.ActualizarPlatoUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Platos", description = "Operaciones relacionadas con la gestión de platos")
@RestController
@RequestMapping(value = "/v1/platos", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class PlatoController {

    private final ActualizarPlatoUseCase actualizarPlatoUseCase;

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
            responseCode = "404",
            description = "Plato no encontrado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = HttpResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "Plato fue modificado concurrentemente",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = HttpResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "422",
            description = "Campos inválidos en la solicitud",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = HttpResponse.class)
            )
    )
    @PatchMapping("/{id}")
    public ResponseEntity<Void> modificarPlato(@PathVariable("id") Long id,
                                               @RequestBody @Valid ActualizarPlatoRequest actualizarPlatoRequest) {
        actualizarPlatoUseCase.execute(id, actualizarPlatoRequest.descripcion(), actualizarPlatoRequest.precio());
        return ResponseEntity.noContent().build();
    }
}