package co.com.plazoleta.usecase.usuario;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.rol.Rol;
import co.com.plazoleta.model.rol.RolEnum;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.UsuarioCommand;
import co.com.plazoleta.model.usuario.gateways.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ObtenerUsuarioPorIdUseCaseTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private ObtenerUsuarioPorIdUseCase obtenerUsuarioPorIdUseCase;

    @Test
    void obtenerUsuarioPorId_usuarioObtenidoConExito() {
        var userId = 1L;
        var usuarioEsperado = Usuario.builder()
                .id(userId)
                .nombre("Johan")
                .documentoIdentidad("183947381")
                .celular("+573123423120")
                .correo("test@test.com")
                .rol(new Rol(RolEnum.PROPIETARIO))
                .build();

        when(usuarioRepository.obtenerUsuarioPorId(userId)).thenReturn(Optional.of(usuarioEsperado));

        var usuario = obtenerUsuarioPorIdUseCase.execute(userId);

        assertEquals(usuarioEsperado.getId(), usuario.getId());
        assertEquals(usuarioEsperado.getRol().getId(), usuario.getRol().getId());
        verify(usuarioRepository).obtenerUsuarioPorId(userId);
    }


    @Test
    void obtenerUsuarioPorId_debeArrojarNoEncontradoException_cuandoOptionalEsVacio() {
        var userId = 1L;

        when(usuarioRepository.obtenerUsuarioPorId(userId)).thenReturn(Optional.empty());

        NoEncontradoException e = assertThrows(NoEncontradoException.class, () -> obtenerUsuarioPorIdUseCase.execute(userId));

        assertEquals(MensajesEnum.USUARIO_NO_ENCONTRADO, e.getMensajesEnum());
        verify(usuarioRepository).obtenerUsuarioPorId(userId);
    }
}