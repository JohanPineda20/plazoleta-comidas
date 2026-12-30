package co.com.plazoleta.usecase.pedido;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.eventos.CambiarEstadoEvento;
import co.com.plazoleta.model.eventos.gateway.PublicadorEventosGateway;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.gateways.GeneradorPinGateway;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EntregarPedidoUseCase {

    private final PedidoRepository pedidoRepository;
    private final AutenticadorGateway autenticadorGateway;
    private final RestauranteRepository restauranteRepository;
    private final GeneradorPinGateway generadorPinGateway;
    private final PublicadorEventosGateway publicadorEventosGateway;

    public void execute(Long pedidoId, String pin) {
        Pedido pedido = pedidoRepository.obtenerPedidoPorIdOError(pedidoId);

        UsuarioAutenticado empleado = autenticadorGateway.obtenerUsuarioAutenticado();

        if (!restauranteRepository.existeEmpleadoEnRestaurante(pedido.getRestauranteId(), empleado.getId())) {
            throw new NoEncontradoException(MensajesEnum.PEDIDO_NO_ENCONTRADO);
        }

        generadorPinGateway.validar(pin);

        CambiarEstadoEvento evento = pedido.entregar(empleado, pin);

        pedidoRepository.actualizarPedido(pedido);

        publicadorEventosGateway.publicar(evento);
    }
}