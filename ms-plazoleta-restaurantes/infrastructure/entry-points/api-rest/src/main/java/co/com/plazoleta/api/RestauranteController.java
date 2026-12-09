package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.*;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.usecase.restaurante.CrearRestauranteUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping(value = "/v1/restaurantes", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class RestauranteController {

    private final CrearRestauranteUseCase crearRestauranteUseCase;

    @PostMapping
    public ResponseEntity<HttpResponse<RestauranteResponse>> crearRestaurante(@RequestBody @Valid RestauranteRequest restauranteRequest) {
        Restaurante restaurante = crearRestauranteUseCase.execute(restauranteRequest.mapearACommand());
        return ResponseEntity.created(URI.create("/restaurantes/" + restaurante.getId()))
                .body(HttpResponse.exitoso(new RestauranteResponse(restaurante)));
    }
}