package co.com.plazoleta.usecase.pedido;

import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoPlato;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import co.com.plazoleta.model.plato.Plato;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CrearPedidoUseCaseTest {

    @Mock
    private PedidoRepository pedidoRepository;

    @Mock
    private PlatoRepository platoRepository;

    @Mock
    private RestauranteRepository restauranteRepository;

    @Mock
    private AutenticadorGateway autenticadorGateway;

    @InjectMocks
    private CrearPedidoUseCase crearPedidoUseCase;

    private final Long id = 1L;
    private final Long restauranteId = id;
    private final Long clienteId = id;
    private final BigDecimal precio = new BigDecimal(1000);

    @Test
    void crearPedido_debeCrearPedidoCorrectamente() {
        var pedidoPlatos = crearPedidoPlatos(id, 2L);
        var platos = List.of(crearPlato(id, precio, true, restauranteId),
                crearPlato(2L, new BigDecimal(1500), true, restauranteId));
        var pedidoEsperado = new Pedido(clienteId, restauranteId, pedidoPlatos);
        var usuario = crearUsuarioAutenticado();
        when(restauranteRepository.existeRestaurantePorId(restauranteId)).thenReturn(true);
        when(autenticadorGateway.obtenerUsuarioAutenticado()).thenReturn(usuario);
        when(pedidoRepository.existePedidoEnProceso(eq(clienteId), eq(restauranteId), any())).thenReturn(false);
        when(platoRepository.obtenerPlatosPorIds(Set.of(id, 2L))).thenReturn(platos);
        when(pedidoRepository.guardarPedido(any(Pedido.class))).thenReturn(pedidoEsperado);

        Pedido resultado = crearPedidoUseCase.execute(restauranteId, pedidoPlatos);

        assertNotNull(resultado);
        assertEquals(pedidoEsperado, resultado);
        assertEquals(precio, pedidoPlatos.getFirst().getPrecio());
        verify(pedidoRepository).guardarPedido(any(Pedido.class));
    }

    @Test
    void execute_debeLanzarConflictoException_cuandoHayPlatoIdDuplicados() {
        var pedidoPlatos = crearPedidoPlatos(id, id);

        assertThrows(ConflictoException.class, () ->
                crearPedidoUseCase.execute(restauranteId, pedidoPlatos)
        );

        verifyNoInteractions(restauranteRepository, autenticadorGateway, platoRepository, pedidoRepository);
    }

    @Test
    void execute_debeLanzarNoEncontradoException_cuandoRestauranteNoExiste() {
        var pedidoPlatos = crearPedidoPlatos(id);
        when(restauranteRepository.existeRestaurantePorId(restauranteId)).thenReturn(false);

        assertThrows(NoEncontradoException.class, () ->
                crearPedidoUseCase.execute(restauranteId, pedidoPlatos)
        );

        verify(restauranteRepository).existeRestaurantePorId(restauranteId);
        verifyNoInteractions(autenticadorGateway, platoRepository, pedidoRepository);
    }

    @Test
    void execute_debeLanzarConflictoException_cuandoClienteTienePedidoEnProceso() {
        var pedidoPlatos = crearPedidoPlatos(id);
        when(restauranteRepository.existeRestaurantePorId(restauranteId)).thenReturn(true);
        when(autenticadorGateway.obtenerUsuarioAutenticado()).thenReturn(crearUsuarioAutenticado());
        when(pedidoRepository.existePedidoEnProceso(eq(clienteId), eq(restauranteId), any())).thenReturn(true);

        assertThrows(ConflictoException.class, () ->
                crearPedidoUseCase.execute(restauranteId, pedidoPlatos)
        );

        verifyNoInteractions(platoRepository);
        verify(pedidoRepository, never()).guardarPedido(any());
    }

    @Test
    void execute_debeLanzarNoEncontradoException_cuandoUnPlatoNoExiste() {
        var pedidoPlatos = crearPedidoPlatos(id, 2L);
        when(restauranteRepository.existeRestaurantePorId(restauranteId)).thenReturn(true);
        when(autenticadorGateway.obtenerUsuarioAutenticado()).thenReturn(crearUsuarioAutenticado());
        when(pedidoRepository.existePedidoEnProceso(eq(clienteId), eq(restauranteId), any())).thenReturn(false);
        when(platoRepository.obtenerPlatosPorIds(Set.of(id, 2L))).thenReturn(List.of(crearPlato(id, precio, true, restauranteId)));

        assertThrows(NoEncontradoException.class, () ->
                crearPedidoUseCase.execute(restauranteId, pedidoPlatos)
        );

        verify(pedidoRepository, never()).guardarPedido(any());
    }

    @Test
    void execute_debeLanzarConflictoException_cuandoPlatoNoPerteneceAlRestaurante() {
        var pedidoPlatos = crearPedidoPlatos(id);
        when(restauranteRepository.existeRestaurantePorId(restauranteId)).thenReturn(true);
        when(autenticadorGateway.obtenerUsuarioAutenticado()).thenReturn(crearUsuarioAutenticado());
        when(pedidoRepository.existePedidoEnProceso(eq(clienteId), eq(restauranteId), any())).thenReturn(false);
        when(platoRepository.obtenerPlatosPorIds(Set.of(id))).thenReturn(List.of(crearPlato(id, precio, true, 2L)));

        assertThrows(ConflictoException.class, () -> crearPedidoUseCase.execute(restauranteId, pedidoPlatos));

        verify(pedidoRepository, never()).guardarPedido(any());
    }

    @Test
    void execute_debeLanzarConflictoException_cuandoPlatoEstaInactivo() {
        var pedidoPlatos = crearPedidoPlatos(id);
        when(restauranteRepository.existeRestaurantePorId(restauranteId)).thenReturn(true);
        when(autenticadorGateway.obtenerUsuarioAutenticado()).thenReturn(crearUsuarioAutenticado());
        when(pedidoRepository.existePedidoEnProceso(eq(clienteId), eq(restauranteId), any())).thenReturn(false);
        when(platoRepository.obtenerPlatosPorIds(Set.of(id))).thenReturn(List.of(crearPlato(id, precio, false, restauranteId)));

        assertThrows(ConflictoException.class, () -> crearPedidoUseCase.execute(restauranteId, pedidoPlatos));

        verify(pedidoRepository, never()).guardarPedido(any());
    }

    private List<PedidoPlato> crearPedidoPlatos(Long... ids) {
        return Arrays.stream(ids)
                .map(id -> new PedidoPlato(id, 1))
                .collect(Collectors.toCollection(ArrayList::new));
    }

    private Plato crearPlato(Long id, BigDecimal precio, Boolean activo, Long restauranteId) {
        var plato = new Plato();
        plato.setId(id);
        plato.setPrecio(precio);
        plato.setActivo(activo);
        plato.setRestauranteId(restauranteId);
        return plato;
    }

    private UsuarioAutenticado crearUsuarioAutenticado() {
        return new UsuarioAutenticado(id, null, null, null);
    }
}