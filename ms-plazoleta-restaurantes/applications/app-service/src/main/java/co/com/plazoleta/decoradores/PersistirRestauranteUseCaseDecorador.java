package co.com.plazoleta.decoradores;

import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.usecase.restaurante.PersistirRestauranteUseCase;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Primary
@Component
public class PersistirRestauranteUseCaseDecorador extends PersistirRestauranteUseCase {


    public PersistirRestauranteUseCaseDecorador(RestauranteRepository restauranteRepository) {
        super(restauranteRepository);
    }

    @Transactional
    @Override
    public Restaurante execute(Restaurante restaurante) {
        return super.execute(restaurante);
    }
}