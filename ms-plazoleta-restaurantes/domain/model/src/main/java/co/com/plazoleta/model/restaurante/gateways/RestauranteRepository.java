package co.com.plazoleta.model.restaurante.gateways;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.restaurante.RestauranteListado;

import java.util.Optional;

public interface RestauranteRepository {
    Restaurante guardarRestaurante(Restaurante restaurante);

    Optional<Restaurante> obtenerRestaurantePorId(Long restauranteId);

    boolean existeRestaurantePorPropietarioId(Long propietarioId);

    void crearEmpleadoEnRestaurante(Long restauranteId, Long empleadoId);

    Pagina<RestauranteListado> obtenerRestauranteListadoPaginado(Paginacion paginacion);

    boolean existeRestaurantePorId(Long restauranteId);

    Optional<Long> obtenerRestauranteIdPorEmpleado(Long empleadoId);

    boolean existeEmpleadoEnRestaurante(Long restauranteId, Long empleadoId);

    default Restaurante obtenerPorIdOError(Long restauranteId) {
        return obtenerRestaurantePorId(restauranteId)
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.RESTAURANTE_NO_ENCONTRADO));
    }
}