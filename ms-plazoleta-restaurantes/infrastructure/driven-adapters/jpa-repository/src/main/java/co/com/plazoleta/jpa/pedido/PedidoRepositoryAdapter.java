package co.com.plazoleta.jpa.pedido;

import co.com.plazoleta.jpa.plato.PlatoJpaRepository;
import co.com.plazoleta.jpa.restaurante.RestauranteJpaRepository;
import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoEstadoEnum;
import co.com.plazoleta.model.pedido.PedidoPlato;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Repository
@RequiredArgsConstructor
public class PedidoRepositoryAdapter implements PedidoRepository {

    private final PedidoJpaRepository pedidoJpaRepository;
    private final RestauranteJpaRepository restauranteJpaRepository;
    private final PlatoJpaRepository platoJpaRepository;

    @Override
    public boolean existePedidoEnProceso(Long clienteId, Long restauranteId, Set<PedidoEstadoEnum> estados) {
        return pedidoJpaRepository.existsByClienteIdAndRestauranteIdAndEstadoIn(clienteId, restauranteId, estados);
    }

    @Override
    public Pedido guardarPedido(Pedido pedido) {
        try {
            PedidoEntity pedidoEntity = new PedidoEntity(pedido, restauranteJpaRepository.getReferenceById(pedido.getRestauranteId()));

            for (PedidoPlato pedidoPlato : pedido.getPlatos()) {
                PedidoPlatoEntity pedidoPlatoEntity = new PedidoPlatoEntity(pedidoPlato, platoJpaRepository.getReferenceById(pedidoPlato.getPlatoId()));
                pedidoEntity.agregarPlato(pedidoPlatoEntity);
            }

            PedidoEntity pedidoGuardado = pedidoJpaRepository.saveAndFlush(pedidoEntity);
            return pedidoGuardado.convertirADominio();
        } catch (DataIntegrityViolationException _) {
            throw new ConflictoException(MensajesEnum.CLIENTE_YA_TIENE_PEDIDO_EN_PROCESO);
        }
    }

    @Override
    public Pagina<Pedido> obtenerPedidosPaginado(Paginacion paginacion, PedidoEstadoEnum estado, Long restauranteId) {
        Pageable pageable = PageRequest.of(paginacion.pagina(), paginacion.tamano(), Sort.Direction.ASC, "fecha", "id");

        Page<PedidoEntity> pedidos = pedidoJpaRepository.obtenerPedidosPaginado(estado, restauranteId, pageable);

        if (pedidos.isEmpty()) {
            return new Pagina<>(List.of(), pedidos.getNumber(), pedidos.getSize(), pedidos.getTotalElements(), pedidos.getTotalPages());
        }

        Set<Long> pedidoIds = pedidos.stream()
                .map(PedidoEntity::getId)
                .collect(Collectors.toSet());

        Map<Long, List<PedidoPlato>> pedidoPlatos = pedidoJpaRepository.findAllByPedidoIdIn(pedidoIds).stream()
                .collect(Collectors.groupingBy(
                        pp -> pp.getPedido().getId(),
                        Collectors.mapping(
                                PedidoPlatoEntity::convertirADominio,
                                Collectors.toList()
                        )
                ));

        List<Pedido> pedidosConPlatos = pedidos.stream()
                .map(pedidoEntity -> pedidoEntity.convertirADominio(pedidoPlatos))
                .toList();

        return new Pagina<>(
                pedidosConPlatos,
                pedidos.getNumber(),
                pedidos.getSize(),
                pedidos.getTotalElements(),
                pedidos.getTotalPages()
        );
    }

    @Override
    public Optional<Pedido> obtenerPedidoPorId(Long pedidoId) {
        return pedidoJpaRepository.findById(pedidoId)
                .map(PedidoEntity::convertirADominioSinPlatos);
    }

    @Override
    public void actualizarPedido(Pedido pedido) {
        PedidoEntity pedidoEntity = pedidoJpaRepository.findById(pedido.getId())
                .orElseThrow(() -> new ConflictoException(MensajesEnum.PEDIDO_NO_ENCONTRADO));

        pedidoEntity.setEmpleadoId(pedido.getEmpleadoId());
        pedidoEntity.setEstado(pedido.getEstado());
        pedidoEntity.setPin(pedido.getPin());
        pedidoEntity.setFechaEntrega(pedido.getFechaEntrega());

        try {
            pedidoJpaRepository.saveAndFlush(pedidoEntity);
        } catch (ObjectOptimisticLockingFailureException _) {
            throw new ConflictoException(MensajesEnum.PEDIDO_YA_FUE_ACTUALIZADO);
        }
    }
}