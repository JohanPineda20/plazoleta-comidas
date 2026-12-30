package co.com.plazoleta.usecase.pedido;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.eventos.CambiarEstadoEvento;
import co.com.plazoleta.model.eventos.gateway.PublicadorEventosGateway;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AsignarPedidoUseCase {

    private final PedidoRepository pedidoRepository;
    private final RestauranteRepository restauranteRepository;
    private final AutenticadorGateway autenticadorGateway;
    private final PublicadorEventosGateway publicadorEventosGateway;

    public void execute(Long pedidoId) {
        Pedido pedido = pedidoRepository.obtenerPedidoPorIdOError(pedidoId);

        UsuarioAutenticado usuarioAutenticado = autenticadorGateway.obtenerUsuarioAutenticado();

        Long restauranteId = restauranteRepository.obtenerRestauranteIdPorEmpleado(usuarioAutenticado.getId())
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.EMPLEADO_SIN_RESTAURANTE));;

        CambiarEstadoEvento evento = pedido.asignarEmpleado(usuarioAutenticado, restauranteId);

        pedidoRepository.actualizarPedido(pedido);

        publicadorEventosGateway.publicar(evento);
    }
}