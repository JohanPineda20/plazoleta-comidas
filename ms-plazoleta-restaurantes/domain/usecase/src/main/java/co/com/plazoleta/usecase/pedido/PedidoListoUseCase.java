package co.com.plazoleta.usecase.pedido;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.eventos.NotificacionEvento;
import co.com.plazoleta.model.eventos.gateway.PublicadorEventosGateway;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.gateways.GeneradorPinGateway;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class PedidoListoUseCase {

    private final PedidoRepository pedidoRepository;
    private final AutenticadorGateway autenticadorGateway;
    private final GeneradorPinGateway generadorPinGateway;
    private final PublicadorEventosGateway publicadorEventosGateway;

    public void execute(Long pedidoId) {
        Pedido pedido = pedidoRepository.obtenerPedidoPorIdOError(pedidoId);

        UsuarioAutenticado empleado = autenticadorGateway.obtenerUsuarioAutenticado();

        String pin = generadorPinGateway.generar();

        pedido.marcarComoListo(empleado.getId(), pin);

        pedidoRepository.actualizarPedido(pedido);

        publicadorEventosGateway.publicar(new NotificacionEvento(pedido.getId(), MensajesEnum.PEDIDO_LISTO.getMensaje().formatted(pin)));
    }

}
