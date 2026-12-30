package co.com.plazoleta.usecase.pedido;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.eventos.CambiarEstadoEvento;
import co.com.plazoleta.model.eventos.gateway.PublicadorEventosGateway;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoEstadoEnum;
import co.com.plazoleta.model.pedido.PedidoPlato;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import co.com.plazoleta.model.plato.Plato;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public class CrearPedidoUseCase {

    private final PedidoRepository pedidoRepository;
    private final PlatoRepository platoRepository;
    private final RestauranteRepository restauranteRepository;
    private final AutenticadorGateway autenticadorGateway;
    private final PublicadorEventosGateway publicadorEventosGateway;

    public Pedido execute(Long restauranteId, List<PedidoPlato> pedidoPlatos) {
        Set<Long> platoIds = pedidoPlatos.stream()
                .map(PedidoPlato::getPlatoId)
                .collect(Collectors.toSet());

        if (platoIds.size() != pedidoPlatos.size()) {
            throw new ConflictoException(MensajesEnum.PLATO_DUPLICADO_EN_PEDIDO);
        }

        if (!restauranteRepository.existeRestaurantePorId(restauranteId)) {
            throw new NoEncontradoException(MensajesEnum.RESTAURANTE_NO_ENCONTRADO);
        }

        UsuarioAutenticado cliente = autenticadorGateway.obtenerUsuarioAutenticado();
        Long clienteId = cliente.getId();

        if (pedidoRepository.existePedidoEnProceso(clienteId, restauranteId, PedidoEstadoEnum.estadosEnProceso())) {
            throw new ConflictoException(MensajesEnum.CLIENTE_YA_TIENE_PEDIDO_EN_PROCESO);
        }

        Map<Long, Plato> platosMap = platoRepository.obtenerPlatosPorIds(platoIds)
                .stream()
                .collect(Collectors.toMap(Plato::getId, Function.identity()));

        for (PedidoPlato pedidoPlato : pedidoPlatos) {
            Long platoId = pedidoPlato.getPlatoId();
            Plato plato = platosMap.get(platoId);

            if (plato == null) {
                throw new NoEncontradoException(MensajesEnum.PLATO_NO_ENCONTRADO);
            }

            if (!plato.perteneceARestaurante(restauranteId)) {
                throw new ConflictoException(MensajesEnum.PLATO_NO_PERTENECE_RESTAURANTE);
            }

            if (Boolean.FALSE.equals(plato.getActivo())) {
                throw new ConflictoException(MensajesEnum.PLATO_INACTIVO);
            }

            pedidoPlato.setPrecio(plato.getPrecio());
        }

        Pedido pedido = pedidoRepository.guardarPedido(new Pedido(clienteId, restauranteId, pedidoPlatos));

        publicadorEventosGateway.publicar(
                new CambiarEstadoEvento(
                pedido.getId(),
                clienteId,
                cliente.getCorreo(),
                pedido.getFecha(),
                null,
                PedidoEstadoEnum.PENDIENTE,
                null,
                null,
                        null
                )
        );

        return pedido;
    }
}