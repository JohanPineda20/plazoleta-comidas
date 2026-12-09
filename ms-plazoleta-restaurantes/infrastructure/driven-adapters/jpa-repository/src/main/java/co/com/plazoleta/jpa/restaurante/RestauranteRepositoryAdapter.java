package co.com.plazoleta.jpa.restaurante;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

@Repository
@RequiredArgsConstructor
public class RestauranteRepositoryAdapter implements RestauranteRepository {

    private final RestauranteJpaRepository restauranteJpaRepository;

    @Override
    public Restaurante guardarRestaurante(Restaurante restaurante) {

        RestauranteEntity restauranteEntity;
        try {
            restauranteEntity = restauranteJpaRepository.save(new RestauranteEntity(restaurante));
        } catch (DataIntegrityViolationException _) {
            if (restauranteJpaRepository.existsByPropietarioId(restaurante.getPropietario().getId())) {
                throw new ConflictoException(MensajesEnum.PROPIETARIO_YA_TIENE_RESTAURANTE);
            }
            throw new ConflictoException(MensajesEnum.RESTAURANTE_YA_EXISTE);
        }

        return restauranteEntity.convertirADominio(restaurante.getPropietario());
    }
}