package co.com.plazoleta.usecase;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.enums.RolEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.restaurante.RestauranteCommand;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.gateways.UsuarioGateway;
import co.com.plazoleta.usecase.restaurante.CrearRestauranteUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CrearRestauranteUseCaseTest {

    @Mock
    private RestauranteRepository restauranteRepository;

    @Mock
    private UsuarioGateway usuarioGateway;

    @InjectMocks
    private CrearRestauranteUseCase crearRestauranteUseCase;

    private RestauranteCommand restauranteCommand;
    private final Long usuarioId = 1L;

    @BeforeEach
    void setUp() {
        restauranteCommand = RestauranteCommand.builder()
                .nombre("Restaurante Prueba")
                .nit("900123456")
                .direccion("Calle 10 # 20-30")
                .telefono("3001234567")
                .urlLogo("https://logo.com/restaurante.png")
                .usuarioId(usuarioId)
                .build();
    }

    @Test
    void crearRestaurante_usuarioCreadoConExito_cuandoUsuarioEsPropietario() {
        Usuario usuario = Usuario.builder()
                .id(usuarioId)
                .rolId(RolEnum.PROPIETARIO.getId())
                .build();
        when(usuarioGateway.obtenerUsuarioPorId(usuarioId)).thenReturn(Optional.of(usuario));
        when(restauranteRepository.guardarRestaurante(any(Restaurante.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Restaurante restaurante = crearRestauranteUseCase.execute(restauranteCommand);

        assertNotNull(restaurante);
        assertEquals(usuarioId, restaurante.getPropietario().getId());
        verify(usuarioGateway).obtenerUsuarioPorId(usuarioId);
        verify(restauranteRepository).guardarRestaurante(any(Restaurante.class));
    }

    @Test
    void crearRestaurante_debeLanzarNoEncontradoException_cuandoUsuarioNoExiste() {
        when(usuarioGateway.obtenerUsuarioPorId(usuarioId))
                .thenReturn(Optional.empty());

        NoEncontradoException exception = assertThrows(
                NoEncontradoException.class,
                () -> crearRestauranteUseCase.execute(restauranteCommand)
        );

        assertEquals(MensajesEnum.USUARIO_NO_ENCONTRADO, exception.getMensajesEnum());
        verify(usuarioGateway).obtenerUsuarioPorId(usuarioId);
        verifyNoInteractions(restauranteRepository);
    }

    @Test
    void crearRestaurante_debeLanzarConflictoException_cuandoUsuarioNoEsPropietario() {
        Usuario usuario = Usuario.builder()
                .id(usuarioId)
                .build();
        when(usuarioGateway.obtenerUsuarioPorId(usuarioId)).thenReturn(Optional.of(usuario));

        ConflictoException exception = assertThrows(
                ConflictoException.class,
                () -> crearRestauranteUseCase.execute(restauranteCommand)
        );

        assertEquals(MensajesEnum.USUARIO_NO_ES_PROPIETARIO, exception.getMensajesEnum());
        verify(usuarioGateway).obtenerUsuarioPorId(usuarioId);
        verifyNoInteractions(restauranteRepository);
    }
}