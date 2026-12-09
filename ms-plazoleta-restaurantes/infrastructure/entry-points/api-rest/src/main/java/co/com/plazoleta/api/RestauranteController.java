package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.*;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.usecase.restaurante.CrearRestauranteUseCase;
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

import java.net.URI;

@Tag(name = "Restaurantes", description = "Operaciones relacionadas con la gestión de restaurantes")
@RestController
@RequestMapping(value = "/v1/restaurantes", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class RestauranteController {

    private final CrearRestauranteUseCase crearRestauranteUseCase;

    @Operation(
            summary = "Crear un nuevo Restaurante",
            description = "Crea restaurantes asociados a un propietario existente en el sistema validando que el usuario sea propietario y que no tenga un restaurante registrado previamente.",
            operationId = "crearRestaurante"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Restaurante creado exitosamente",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = RestauranteResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Usuario no encontrado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = HttpResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "Usuario debe ser propietario o ya tiene un restaurante registrado",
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
    @PostMapping
    public ResponseEntity<HttpResponse<RestauranteResponse>> crearRestaurante(@RequestBody @Valid RestauranteRequest restauranteRequest) {
        Restaurante restaurante = crearRestauranteUseCase.execute(restauranteRequest.mapearACommand());
        return ResponseEntity.created(URI.create("/restaurantes/" + restaurante.getId()))
                .body(HttpResponse.exitoso(new RestauranteResponse(restaurante)));
    }
}