package co.com.plazoleta.usecase.restaurante;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class PersistirRestauranteUseCase {

    private final RestauranteRepository restauranteRepository;

    public Restaurante execute(Restaurante restaurante) {
        if (restauranteRepository.existeRestaurantePorPropietarioId(restaurante.getPropietarioId())) {
            throw new ConflictoException(MensajesEnum.PROPIETARIO_YA_TIENE_RESTAURANTE);
        }
        return restauranteRepository.guardarRestaurante(restaurante);
    }
}