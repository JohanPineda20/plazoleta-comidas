package co.com.plazoleta.usecase.pedido;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoEstadoEnum;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AsignarPedidoUseCaseTest {

    @Mock
    private PedidoRepository pedidoRepository;

    @Mock
    private RestauranteRepository restauranteRepository;

    @Mock
    private AutenticadorGateway autenticadorGateway;

    @InjectMocks
    private AsignarPedidoUseCase useCase;

    private final Long pedidoId = 1L;
    private final Long empleadoId = 10L;
    private final Long restauranteId = 20L;
    private UsuarioAutenticado usuarioAutenticado = new UsuarioAutenticado(empleadoId, null, null, null);

    @Test
    void execute_debeAsignarEmpleadoCuandoPedidoEsPendiente() {
        var pedido = crearPedido(PedidoEstadoEnum.PENDIENTE, restauranteId);
        when(pedidoRepository.obtenerPedidoPorId(pedidoId)).thenReturn(Optional.of(pedido));
        when(restauranteRepository.obtenerRestauranteIdPorEmpleado(empleadoId)).thenReturn(Optional.of(restauranteId));
        when(autenticadorGateway.obtenerUsuarioAutenticado()).thenReturn(usuarioAutenticado);

        useCase.execute(pedidoId);

        assertEquals(empleadoId, pedido.getEmpleadoId());
        assertEquals(PedidoEstadoEnum.EN_PREPARACION, pedido.getEstado());
        verify(pedidoRepository).actualizarPedido(pedido);
    }

    @Test
    void execute_debeLanzarExcepcionCuandoPedidoNoExiste() {
        when(pedidoRepository.obtenerPedidoPorId(pedidoId)).thenReturn(Optional.empty());

        NoEncontradoException exception = assertThrows(
                NoEncontradoException.class,
                () -> useCase.execute(pedidoId)
        );

        assertEquals(MensajesEnum.PEDIDO_NO_ENCONTRADO, exception.getMensajesEnum());
        verifyNoInteractions(restauranteRepository, autenticadorGateway);
        verify(pedidoRepository, never()).actualizarPedido(any());
    }

    @Test
    void execute_debeLanzarExcepcionCuandoEmpleadoNoTieneRestaurante() {
        var pedido = crearPedido(PedidoEstadoEnum.PENDIENTE, restauranteId);
        when(pedidoRepository.obtenerPedidoPorId(pedidoId)).thenReturn(Optional.of(pedido));
        when(restauranteRepository.obtenerRestauranteIdPorEmpleado(empleadoId)).thenReturn(Optional.empty());
        when(autenticadorGateway.obtenerUsuarioAutenticado()).thenReturn(usuarioAutenticado);

        NoEncontradoException exception = assertThrows(
                NoEncontradoException.class,
                () -> useCase.execute(pedidoId)
        );

        assertEquals(MensajesEnum.EMPLEADO_SIN_RESTAURANTE, exception.getMensajesEnum());
        verify(pedidoRepository, never()).actualizarPedido(any());
    }

    @Test
    void execute_debeLanzarExcepcionCuandoPedidoPerteneceAOtroRestaurante() {
        var pedido = crearPedido(PedidoEstadoEnum.PENDIENTE, 30L);
        when(pedidoRepository.obtenerPedidoPorId(pedidoId)).thenReturn(Optional.of(pedido));
        when(restauranteRepository.obtenerRestauranteIdPorEmpleado(empleadoId)).thenReturn(Optional.of(restauranteId));
        when(autenticadorGateway.obtenerUsuarioAutenticado()).thenReturn(usuarioAutenticado);

        NoEncontradoException exception = assertThrows(
                NoEncontradoException.class,
                () -> useCase.execute(pedidoId)
        );

        assertEquals(MensajesEnum.PEDIDO_NO_ENCONTRADO, exception.getMensajesEnum());
        verify(pedidoRepository, never()).actualizarPedido(any());
    }

    @Test
    void execute_debeLanzarExcepcionCuandoPedidoNoEstaPendiente() {
        var pedido = crearPedido(PedidoEstadoEnum.EN_PREPARACION, restauranteId);
        when(pedidoRepository.obtenerPedidoPorId(pedidoId)).thenReturn(Optional.of(pedido));
        when(restauranteRepository.obtenerRestauranteIdPorEmpleado(empleadoId)).thenReturn(Optional.of(restauranteId));
        when(autenticadorGateway.obtenerUsuarioAutenticado()).thenReturn(usuarioAutenticado);

        ConflictoException exception = assertThrows(
                ConflictoException.class,
                () -> useCase.execute(pedidoId)
        );

        assertEquals(MensajesEnum.PEDIDO_NO_PENDIENTE, exception.getMensajesEnum());
        verify(pedidoRepository, never()).actualizarPedido(any());
    }

    private Pedido crearPedido(PedidoEstadoEnum estado, Long restauranteId) {
        Pedido pedido = new Pedido();
        pedido.setId(pedidoId);
        pedido.setEstado(estado);
        pedido.setRestauranteId(restauranteId);
        return pedido;
    }
}
