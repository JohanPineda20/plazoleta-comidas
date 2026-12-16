package co.com.plazoleta.usecase.plato;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.plato.PlatoDetalle;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import co.com.plazoleta.model.restaurante.RestauranteListado;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ListarPlatosDeRestauranteUseCase {

    private final RestauranteRepository restauranteRepository;
    private final PlatoRepository platoRepository;

    public Pagina<PlatoDetalle> execute(Long restauranteId, Paginacion paginacion, Long categoriaId) {
        if (!restauranteRepository.existeRestaurantePorId(restauranteId)) {
            throw new NoEncontradoException(MensajesEnum.RESTAURANTE_NO_ENCONTRADO);
        }
        return platoRepository.obtenerPlatosDeRestaurantePaginado(restauranteId, paginacion, categoriaId);
    }
}