package co.com.plazoleta.usecase.restaurante;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.AutorizacionException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class CrearEmpleadoUseCaseTest {

    @Mock
    private RestauranteRepository restauranteRepository;

    @Mock
    private AutenticadorGateway autenticadorGateway;

    @Mock
    private Restaurante restaurante;

    @Mock
    private UsuarioAutenticado usuarioAutenticado;

    @InjectMocks
    private CrearEmpleadoUseCase crearEmpleadoUseCase;

    private Long restauranteId = 1L;
    private Long empleadoId = 2L;

    @Test
    void crearEmpleado_debeCrearEmplead_cuandoPropietarioEsValido() {
        when(restauranteRepository.obtenerPorIdOError(restauranteId))
                .thenReturn(restaurante);
        when(autenticadorGateway.obtenerUsuarioAutenticado())
                .thenReturn(usuarioAutenticado);

        crearEmpleadoUseCase.execute(restauranteId, empleadoId);

        verify(restauranteRepository).obtenerPorIdOError(restauranteId);
        verify(autenticadorGateway).obtenerUsuarioAutenticado();
        verify(restaurante).validarPropietario(usuarioAutenticado);
        verify(restauranteRepository).crearEmpleadoEnRestaurante(restauranteId, empleadoId);
    }

    @Test
    void execute_debeLanzarExcepcion_cuandoRestauranteNoExiste() {
        when(restauranteRepository.obtenerPorIdOError(restauranteId))
                .thenThrow(new NoEncontradoException(MensajesEnum.RESTAURANTE_NO_ENCONTRADO));

        assertThrows(NoEncontradoException.class, () -> crearEmpleadoUseCase.execute(restauranteId, empleadoId));

        verifyNoInteractions(autenticadorGateway);
        verifyNoInteractions(restaurante);
        verify(restauranteRepository, never())
                .crearEmpleadoEnRestaurante(anyLong(), anyLong());
    }

    @Test
    void execute_debeLanzarExcepcion_cuandoUsuarioNoEsPropietario() {
        when(restauranteRepository.obtenerPorIdOError(restauranteId))
                .thenReturn(restaurante);

        when(autenticadorGateway.obtenerUsuarioAutenticado())
                .thenReturn(usuarioAutenticado);

        doThrow(new AutorizacionException(MensajesEnum.ACCESO_DENEGADO))
                .when(restaurante)
                .validarPropietario(usuarioAutenticado);

        assertThrows(
                AutorizacionException.class,
                () -> crearEmpleadoUseCase.execute(restauranteId, empleadoId)
        );

        verify(restaurante).validarPropietario(usuarioAutenticado);
        verify(restauranteRepository, never())
                .crearEmpleadoEnRestaurante(anyLong(), anyLong());
    }
}