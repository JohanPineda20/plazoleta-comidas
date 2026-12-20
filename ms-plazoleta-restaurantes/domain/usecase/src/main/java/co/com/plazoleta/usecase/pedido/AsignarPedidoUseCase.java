package co.com.plazoleta.usecase.pedido;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class AsignarPedidoUseCase {

    private final PedidoRepository pedidoRepository;
    private final RestauranteRepository restauranteRepository;
    private final AutenticadorGateway autenticadorGateway;

    public void execute(Long pedidoId) {
        Pedido pedido = pedidoRepository.obtenerPedidoPorId(pedidoId)
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.PEDIDO_NO_ENCONTRADO));

        Long empleadoId = autenticadorGateway.obtenerUsuarioAutenticado().getId();

        Long restauranteId = restauranteRepository.obtenerRestauranteIdPorEmpleado(empleadoId)
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.EMPLEADO_SIN_RESTAURANTE));;

        pedido.asignarEmpleado(empleadoId, restauranteId);

        pedidoRepository.actualizarPedido(pedido);
    }
}