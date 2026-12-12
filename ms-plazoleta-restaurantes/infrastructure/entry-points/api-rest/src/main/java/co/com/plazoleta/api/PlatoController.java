package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.request.ActualizarPlatoRequest;
import co.com.plazoleta.usecase.plato.ActualizarPlatoUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/v1/platos", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class PlatoController {

    private final ActualizarPlatoUseCase actualizarPlatoUseCase;

    @PatchMapping("/{id}")
    public ResponseEntity<Void> modificarPlato(@PathVariable("id") Long id,
                                               @RequestBody @Valid ActualizarPlatoRequest actualizarPlatoRequest) {
        actualizarPlatoUseCase.execute(id, actualizarPlatoRequest.descripcion(), actualizarPlatoRequest.precio());
        return ResponseEntity.noContent().build();
    }
}