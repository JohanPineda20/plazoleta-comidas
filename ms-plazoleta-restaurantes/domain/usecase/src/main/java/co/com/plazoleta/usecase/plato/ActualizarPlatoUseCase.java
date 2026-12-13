package co.com.plazoleta.usecase.plato;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;

import java.math.BigDecimal;

@RequiredArgsConstructor
public class ActualizarPlatoUseCase {

    private final PlatoRepository platoRepository;
    private final AutenticadorGateway autenticadorGateway;

    public void execute(Long platoId, String descripcion, BigDecimal precio) {
        var plato = platoRepository.obtenerPlatoConPropietarioPorId(platoId)
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.PLATO_NO_ENCONTRADO));

        plato.validarPropietario(autenticadorGateway.obtenerUsuarioAutenticado());

        if (!plato.actualizar(descripcion, precio)) {
            return;
        }

        platoRepository.actualizarPlato(plato);
    }
}
