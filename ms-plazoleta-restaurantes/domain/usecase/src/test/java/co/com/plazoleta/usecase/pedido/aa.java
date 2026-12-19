package co.com.plazoleta.usecase.pedido;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoEstadoEnum;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import co.com.plazoleta.model.plato.PlatoDetalle;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ListarPedidoPorUsuarioAutenticadoUseCaseTest {

    @Mock
    private PedidoRepository pedidoRepository;

    @Mock
    private RestauranteRepository restauranteRepository;

    @Mock
    private AutenticadorGateway autenticadorGateway;

    @InjectMocks
    private ListarPedidoPorUsuarioAutenticadoUseCase listarPedidoPorUsuarioAutenticadoUseCase;

    private final Long empleadoId = 10L;
    private final Paginacion paginacion = new Paginacion(0, 10);
    private final PedidoEstadoEnum estado = PedidoEstadoEnum.PENDIENTE;
    private final UsuarioAutenticado autenticado = new UsuarioAutenticado(empleadoId, null, null, null);

    @Test
    void listarPedidos_debeRetornarPedidosDelRestauranteDelEmpleado() {
        Long restauranteId = 20L;
        List<Pedido> pedidos = Collections.singletonList(new Pedido());
        Pagina<Pedido> pedidosPaginados = new Pagina<>(pedidos, paginacion.pagina(), paginacion.tamano(), pedidos.size(), pedidos.size());
        when(autenticadorGateway.obtenerUsuarioAutenticado())
                .thenReturn(autenticado);
        when(restauranteRepository.obtenerRestauranteIdPorEmpleado(empleadoId))
                .thenReturn(Optional.of(restauranteId));
        when(pedidoRepository.obtenerPedidosPaginado(paginacion, estado, restauranteId))
                .thenReturn(pedidosPaginados);

        var resultado = listarPedidoPorUsuarioAutenticadoUseCase.execute(paginacion, estado);

        assertFalse(resultado.contenido().isEmpty());
        verify(autenticadorGateway).obtenerUsuarioAutenticado();
        verify(restauranteRepository).obtenerRestauranteIdPorEmpleado(empleadoId);
        verify(pedidoRepository).obtenerPedidosPaginado(paginacion, estado, restauranteId);
    }

    @Test
    void listarPedidos_debeLanzarExcepcion_cuandoEmpleadoNoTieneRestaurante() {
        when(autenticadorGateway.obtenerUsuarioAutenticado()).thenReturn(autenticado);
        when(restauranteRepository.obtenerRestauranteIdPorEmpleado(empleadoId)).thenReturn(Optional.empty());

        NoEncontradoException exception = assertThrows(
                NoEncontradoException.class,
                () -> listarPedidoPorUsuarioAutenticadoUseCase.execute(paginacion, estado)
        );

        assertEquals(MensajesEnum.EMPLEADO_SIN_RESTAURANTE, exception.getMensajesEnum());
        verify(autenticadorGateway).obtenerUsuarioAutenticado();
        verify(restauranteRepository).obtenerRestauranteIdPorEmpleado(empleadoId);
        verifyNoInteractions(pedidoRepository);
    }
}
