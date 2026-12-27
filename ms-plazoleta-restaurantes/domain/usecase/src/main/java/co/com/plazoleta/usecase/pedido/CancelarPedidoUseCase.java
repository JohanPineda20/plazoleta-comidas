package co.com.plazoleta.usecase.pedido;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.eventos.CancelarPedidoRechazadoEvento;
import co.com.plazoleta.model.eventos.NotificacionEvento;
import co.com.plazoleta.model.eventos.gateway.PublicadorEventosGateway;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.gateways.GeneradorPinGateway;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CancelarPedidoUseCase {

    private final PedidoRepository pedidoRepository;
    private final AutenticadorGateway autenticadorGateway;
    private final PublicadorEventosGateway publicadorEventosGateway;

    public void execute(Long pedidoId) {
        Pedido pedido = pedidoRepository.obtenerPedidoPorIdOError(pedidoId);

        UsuarioAutenticado usuarioAutenticado = autenticadorGateway.obtenerUsuarioAutenticado();

        try {
            pedido.cancelar(usuarioAutenticado.getId());
            pedidoRepository.actualizarPedido(pedido);
        } catch (ConflictoException ex) {
            MensajesEnum mensaje = ex.getMensajesEnum();
            if (MensajesEnum.PEDIDO_YA_FUE_ACTUALIZADO.equals(mensaje) || MensajesEnum.PEDIDO_NO_PENDIENTE.equals(mensaje)) {
                publicadorEventosGateway.publicar(new CancelarPedidoRechazadoEvento(usuarioAutenticado.getId(), MensajesEnum.PEDIDO_NO_CANCELADO.getMensaje()));
            }
            throw ex;
        }
    }
}