package co.com.plazoleta.model.plato.gateways;

import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.plato.Plato;
import co.com.plazoleta.model.plato.PlatoConPropietario;
import co.com.plazoleta.model.plato.PlatoDetalle;

import java.util.*;

public interface PlatoRepository {
    Plato guardarPlato(Plato plato);

    Optional<PlatoConPropietario> obtenerPlatoConPropietarioPorId(Long platoId);

    void actualizarPlato(PlatoConPropietario plato);

    Pagina<PlatoDetalle> obtenerPlatosPorRestaurantePaginado(Long restauranteId, Paginacion paginacion, Long categoriaId);

    List<Plato> obtenerPlatosPorIds(Set<Long> platoIds);
}
