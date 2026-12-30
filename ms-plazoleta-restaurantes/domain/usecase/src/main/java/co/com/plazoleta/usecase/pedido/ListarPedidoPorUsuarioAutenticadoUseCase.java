package co.com.plazoleta.usecase.pedido;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoEstadoEnum;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ListarPedidoPorUsuarioAutenticadoUseCase {

    private final PedidoRepository pedidoRepository;
    private final RestauranteRepository restauranteRepository;
    private final AutenticadorGateway autenticadorGateway;

    public Pagina<Pedido> execute(Paginacion paginacion, PedidoEstadoEnum estado) {
        Long empleadoId = autenticadorGateway.obtenerUsuarioAutenticado().getId();

        Long restauranteId = restauranteRepository.obtenerRestauranteIdPorEmpleado(empleadoId)
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.EMPLEADO_SIN_RESTAURANTE));

        return pedidoRepository.obtenerPedidosPaginado(paginacion, estado, restauranteId);
    }
}