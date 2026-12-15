package co.com.plazoleta.usecase.restaurante;

import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.restaurante.RestauranteListado;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ListarRestaurantesUseCase {

    private final RestauranteRepository restauranteRepository;

    public Pagina<RestauranteListado> execute(int pagina, int tamano) {
        return restauranteRepository.obtenerRestauranteListadoPaginado(pagina, tamano);
    }
}