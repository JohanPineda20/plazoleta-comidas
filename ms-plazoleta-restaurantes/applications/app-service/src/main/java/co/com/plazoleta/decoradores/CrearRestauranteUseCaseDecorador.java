package co.com.plazoleta.decoradores;

import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.restaurante.RestauranteCommand;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.gateways.UsuarioGateway;
import co.com.plazoleta.usecase.restaurante.CrearRestauranteUseCase;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Primary
@Component
public class CrearRestauranteUseCaseDecorador extends CrearRestauranteUseCase {


    public CrearRestauranteUseCaseDecorador(RestauranteRepository restauranteRepository, UsuarioGateway usuarioGateway) {
        super(restauranteRepository, usuarioGateway);
    }

    @Transactional
    @Override
    public Restaurante execute(RestauranteCommand restauranteCommand) {
        return super.execute(restauranteCommand);
    }
}