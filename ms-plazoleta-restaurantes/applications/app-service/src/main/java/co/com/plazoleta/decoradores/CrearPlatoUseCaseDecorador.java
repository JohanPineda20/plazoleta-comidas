package co.com.plazoleta.decoradores;

import co.com.plazoleta.model.categoria.gateways.CategoriaRepository;
import co.com.plazoleta.model.plato.Plato;
import co.com.plazoleta.model.plato.PlatoDetalle;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import co.com.plazoleta.usecase.plato.CrearPlatoUseCase;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Primary
@Component
public class CrearPlatoUseCaseDecorador extends CrearPlatoUseCase {

    public CrearPlatoUseCaseDecorador(CategoriaRepository categoriaRepository,
                                      RestauranteRepository restauranteRepository,
                                      PlatoRepository platoRepository,
                                      AutenticadorGateway autenticadorGateway) {
        super(categoriaRepository, restauranteRepository, platoRepository, autenticadorGateway);
    }

    @Transactional
    @Override
    public PlatoDetalle execute(Plato plato) {
        return super.execute(plato);
    }
}