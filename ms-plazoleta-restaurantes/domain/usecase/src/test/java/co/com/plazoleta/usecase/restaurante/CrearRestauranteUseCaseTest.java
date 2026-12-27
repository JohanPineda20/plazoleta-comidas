package co.com.plazoleta.usecase.restaurante;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.enums.RolEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.restaurante.RestauranteDetalle;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.gateways.UsuarioGateway;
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
    private UsuarioGateway usuarioGateway;

    @Mock
    private PersistirRestauranteUseCase persistirRestauranteUseCase;

    @InjectMocks
    private CrearRestauranteUseCase crearRestauranteUseCase;

    private Restaurante restaurante;
    private final Long propietarioId = 1L;

    @BeforeEach
    void setUp() {
        restaurante = Restaurante.builder()
                .nombre("Restaurante Prueba")
                .nit("900123456")
                .direccion("Calle 10 # 20-30")
                .telefono("3001234567")
                .urlLogo("https://logo.com/restaurante.png")
                .propietarioId(propietarioId)
                .build();
    }

    @Test
    void crearRestaurante_usuarioCreadoConExito_cuandoUsuarioEsPropietario() {
        Usuario usuario = Usuario.builder()
                .id(propietarioId)
                .rolId(RolEnum.PROPIETARIO.getId())
                .build();
        when(usuarioGateway.obtenerUsuarioPorIdOError(propietarioId)).thenReturn(usuario);
        when(persistirRestauranteUseCase.execute(any(Restaurante.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        RestauranteDetalle restauranteCreado = crearRestauranteUseCase.execute(restaurante);

        assertNotNull(restauranteCreado);
        assertEquals(propietarioId, restauranteCreado.getPropietario().getId());
        verify(usuarioGateway).obtenerUsuarioPorIdOError(propietarioId);
        verify(persistirRestauranteUseCase).execute(any(Restaurante.class));
    }

    @Test
    void crearRestaurante_debeLanzarNoEncontradoException_cuandoUsuarioNoExiste() {
        when(usuarioGateway.obtenerUsuarioPorIdOError(propietarioId))
                .thenThrow(new NoEncontradoException(MensajesEnum.USUARIO_NO_ENCONTRADO));

        NoEncontradoException exception = assertThrows(
                NoEncontradoException.class,
                () -> crearRestauranteUseCase.execute(restaurante)
        );

        assertEquals(MensajesEnum.USUARIO_NO_ENCONTRADO, exception.getMensajesEnum());
        verify(usuarioGateway).obtenerUsuarioPorIdOError(propietarioId);
        verifyNoInteractions(persistirRestauranteUseCase);
    }

    @Test
    void crearRestaurante_debeLanzarConflictoException_cuandoUsuarioNoEsPropietario() {
        Usuario usuario = Usuario.builder()
                .id(propietarioId)
                .build();
        when(usuarioGateway.obtenerUsuarioPorIdOError(propietarioId)).thenReturn(usuario);

        ConflictoException exception = assertThrows(
                ConflictoException.class,
                () -> crearRestauranteUseCase.execute(restaurante)
        );

        assertEquals(MensajesEnum.USUARIO_NO_ES_PROPIETARIO, exception.getMensajesEnum());
        verify(usuarioGateway).obtenerUsuarioPorIdOError(propietarioId);
        verifyNoInteractions(persistirRestauranteUseCase);
    }
}