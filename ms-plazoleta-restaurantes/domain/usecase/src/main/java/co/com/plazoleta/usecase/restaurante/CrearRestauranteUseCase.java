package co.com.plazoleta.usecase.restaurante;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.enums.RolEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.restaurante.RestauranteCommand;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.gateways.UsuarioGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CrearRestauranteUseCase {

    private final RestauranteRepository restauranteRepository;
    private final UsuarioGateway usuarioGateway;

    public Restaurante execute(RestauranteCommand restauranteCommand) {

        var propietario = usuarioGateway.obtenerUsuarioPorId(restauranteCommand.getUsuarioId())
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.USUARIO_NO_ENCONTRADO));

        if (!propietario.tieneRol(RolEnum.PROPIETARIO)) {
            throw new ConflictoException(MensajesEnum.USUARIO_NO_ES_PROPIETARIO);
        }

        var restaurante = new Restaurante(restauranteCommand, propietario);

        return restauranteRepository.guardarRestaurante(restaurante);
    }
}
