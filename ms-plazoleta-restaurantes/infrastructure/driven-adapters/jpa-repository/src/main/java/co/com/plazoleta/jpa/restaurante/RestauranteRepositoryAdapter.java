package co.com.plazoleta.jpa.restaurante;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.metricas.RankingEmpleados;
import co.com.plazoleta.model.metricas.TiempoPedidosEntregado;
import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.restaurante.RestauranteListado;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.IntStream;

@Repository
@RequiredArgsConstructor
public class RestauranteRepositoryAdapter implements RestauranteRepository {

    private final RestauranteJpaRepository restauranteJpaRepository;
    private final RestauranteEmpleadoJpaRepository restauranteEmpleadoJpaRepository;

    @Override
    public Restaurante guardarRestaurante(Restaurante restaurante) {
        try {
            RestauranteEntity restauranteEntity = restauranteJpaRepository.saveAndFlush(new RestauranteEntity(restaurante));
            return restauranteEntity.convertirADominio();
        } catch (DataIntegrityViolationException _) {
            throw new ConflictoException(MensajesEnum.RESTAURANTE_YA_EXISTE);
        }
    }

    @Override
    public Optional<Restaurante> obtenerRestaurantePorId(Long id) {
        return restauranteJpaRepository.findById(id)
                .map(RestauranteEntity::convertirADominio);
    }

    @Override
    public boolean existeRestaurantePorPropietarioId(Long propietarioId) {
        return restauranteJpaRepository.existsByPropietarioId(propietarioId);
    }

    @Override
    public void crearEmpleadoEnRestaurante(Long restauranteId, Long empleadoId) {
        try {
            RestauranteEmpleadoEntity restauranteEmpleadoEntity = new RestauranteEmpleadoEntity(
                    empleadoId,
                    restauranteJpaRepository.getReferenceById(restauranteId)
            );
            restauranteEmpleadoJpaRepository.save(restauranteEmpleadoEntity);
        } catch (DataIntegrityViolationException _) {
            throw new ConflictoException(MensajesEnum.EMPLEADO_YA_EXISTE);
        }
    }

    @Override
    public boolean existeRestaurantePorId(Long restauranteId) {
        return restauranteJpaRepository.existsById(restauranteId);
    }

    @Override
    public Optional<Long> obtenerRestauranteIdPorEmpleado(Long empleadoId) {
        return restauranteEmpleadoJpaRepository.findByEmpleadoId(empleadoId)
                .map(RestauranteEmpleadoEntity::getRestaurante)
                .map(RestauranteEntity::getId);
    }

    @Override
    public boolean existeEmpleadoEnRestaurante(Long restauranteId, Long empleadoId) {
        return restauranteEmpleadoJpaRepository.existsByRestauranteIdAndEmpleadoId(restauranteId, empleadoId);
    }

    @Override
    public Optional<Long> obtenerRestauranteIdPorPropietario(Long propietarioId) {
        return restauranteJpaRepository.findByPropietarioId(propietarioId);
    }

    @Override
    public Pagina<TiempoPedidosEntregado> obtenerTiempoPedidosEntregado(Long restauranteId, Paginacion paginacion) {
        Pageable pageable = PageRequest.of(paginacion.pagina(), paginacion.tamano(), Sort.Direction.DESC, "fecha");
        Page<TiempoPedidosEntregado> tiemposPaginados = restauranteJpaRepository.obtenerTiempoPedidosEntregados(restauranteId, pageable)
                .map(TiempoPedidosEntregadosProjection::convertirADominio);
        return new Pagina<>(
                tiemposPaginados.getContent(),
                tiemposPaginados.getNumber(),
                tiemposPaginados.getSize(),
                tiemposPaginados.getTotalElements(),
                tiemposPaginados.getTotalPages()
        );
    }

    @Override
    public List<RankingEmpleados> obtenerRankingEmpleados(Long restauranteId) {
        var ranking = restauranteJpaRepository.obtenerRankingEmpleados(restauranteId);
        return IntStream.range(0, ranking.size())
                .mapToObj(i -> ranking.get(i).convertirADominio(i + 1))
                .toList();
    }

    @Override
    public Pagina<RestauranteListado> obtenerRestauranteListadoPaginado(Paginacion paginacion) {
        Pageable pageable = PageRequest.of(paginacion.pagina(), paginacion.tamano(), Sort.Direction.ASC, "nombre");
        Page<RestauranteListadoProjection> restauranteListadoPaginado = restauranteJpaRepository.findAllBy(pageable);
        List<RestauranteListado> restauranteListado = restauranteListadoPaginado.stream()
                .map(RestauranteListadoProjection::convertirADominio)
                .toList();
        return new Pagina<>(
                restauranteListado,
                restauranteListadoPaginado.getNumber(),
                restauranteListadoPaginado.getSize(),
                restauranteListadoPaginado.getTotalElements(),
                restauranteListadoPaginado.getTotalPages()
        );
    }
}