package co.com.plazoleta.usecase.restaurante;

import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.restaurante.RestauranteListado;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ListarRestaurantesUseCase {

    private final RestauranteRepository restauranteRepository;

    public Pagina<RestauranteListado> execute(Paginacion paginacion) {
        return restauranteRepository.obtenerRestauranteListadoPaginado(paginacion);
    }
}