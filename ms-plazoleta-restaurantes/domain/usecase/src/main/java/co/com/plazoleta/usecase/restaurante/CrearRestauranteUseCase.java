package co.com.plazoleta.usecase.restaurante;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.enums.RolEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.restaurante.RestauranteDetalle;
import co.com.plazoleta.model.usuario.gateways.UsuarioGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CrearRestauranteUseCase {

    private final UsuarioGateway usuarioGateway;
    private final PersistirRestauranteUseCase persistirRestauranteUseCase;

    public RestauranteDetalle execute(Restaurante restaurante) {
        var propietario = usuarioGateway.obtenerUsuarioPorId(restaurante.getPropietarioId())
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.USUARIO_NO_ENCONTRADO));

        if (!propietario.tieneRol(RolEnum.PROPIETARIO)) {
            throw new ConflictoException(MensajesEnum.USUARIO_NO_ES_PROPIETARIO);
        }

        Restaurante restauranteCreado = persistirRestauranteUseCase.execute(restaurante);
        return new RestauranteDetalle(restauranteCreado, propietario);
    }
}