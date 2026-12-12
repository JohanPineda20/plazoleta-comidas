package co.com.plazoleta.usecase.plato;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@RequiredArgsConstructor
public class ActualizarPlatoUseCase {

    private final PlatoRepository platoRepository;

    public void execute(Long platoId, String descripcion, BigDecimal precio) {
        var plato = platoRepository.obtenerPlatoConPropietarioPorId(platoId)
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.PLATO_NO_ENCONTRADO));

        //TODO: Validar que el propietario del plato sea el mismo que el del restaurante antes de actualizar

        if (!plato.actualizar(descripcion, precio)) {
            return;
        }

        platoRepository.actualizarPlato(plato);
    }
}
