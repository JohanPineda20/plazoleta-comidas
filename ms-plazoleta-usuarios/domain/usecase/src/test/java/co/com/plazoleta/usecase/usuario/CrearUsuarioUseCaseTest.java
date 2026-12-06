package co.com.plazoleta.usecase.usuario;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.rol.Rol;
import co.com.plazoleta.model.rol.RolEnum;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.UsuarioCommand;
import co.com.plazoleta.model.usuario.gateways.CodificadorClavePort;
import co.com.plazoleta.model.usuario.gateways.UsuarioRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CrearUsuarioUseCaseTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @Mock
    private CodificadorClavePort codificadorClavePort;

    @InjectMocks
    private CrearUsuarioUseCase crearUsuarioUseCase;

    @Test
    void crearUserUseCase_usuarioCreadoConExito() {
        var userId = 1L;
        var claveCodificada = "e3b0c4493a49852b855";
        var usuarioCommand = UsuarioCommand.builder()
                .nombre("Juan")
                .apellido("Perez")
                .documentoIdentidad("123456789")
                .celular("3001234567")
                .fechaNacimiento(LocalDate.of(2000, 1, 1))
                .correo("juan.perez@example.com")
                .clave("admin123")
                .build();
        var usuario = Usuario.builder().
                id(userId).
                nombre(usuarioCommand.getNombre()).
                documentoIdentidad(usuarioCommand.getDocumentoIdentidad()).
                fechaNacimiento(usuarioCommand.getFechaNacimiento()).
                correo(usuarioCommand.getCorreo()).
                rol(new Rol(RolEnum.PROPIETARIO.getId(), RolEnum.PROPIETARIO.getNombre())).
                build();

        when(codificadorClavePort.codificar(usuarioCommand.getClave())).thenReturn(claveCodificada);
        when(usuarioRepository.guardarUsuario(any(), eq(claveCodificada))).thenReturn(usuario);

        var usuarioCreado = crearUsuarioUseCase.execute(usuarioCommand);

        assertEquals(usuario.getId(), usuarioCreado.getId());
        assertEquals(usuario.getRol().getId(), usuarioCreado.getRol().getId());
        verify(codificadorClavePort).codificar(usuarioCommand.getClave());
        verify(usuarioRepository).guardarUsuario(any(), eq(claveCodificada));
    }

    @Test
    void crearUserUseCase_deberiaArrojarConflictoException_cuandoUsuarioEsMenorDeEdad() {
        var usuarioCommand = UsuarioCommand.builder()
                .nombre("Juan")
                .apellido("Perez")
                .documentoIdentidad("123456789")
                .celular("3001234567")
                .fechaNacimiento(LocalDate.now().minusYears(1))
                .correo("juan.perez@example.com")
                .clave("admin123")
                .build();

        ConflictoException ex = assertThrows(ConflictoException.class, () -> crearUsuarioUseCase.execute(usuarioCommand));

        assertEquals(MensajesEnum.MAYOR_EDAD, ex.getMensajesEnum());
        verifyNoInteractions(usuarioRepository);
        verifyNoInteractions(codificadorClavePort);
    }

    @Test
    void crearUserUseCase_deberiaArrojarConflictoException_cuandoUsuarioYaExiste() {
        var claveCodificada = "e3b0c4493a49852b855";
        var usuarioCommand = UsuarioCommand.builder()
                .nombre("Juan")
                .apellido("Perez")
                .documentoIdentidad("123456789")
                .celular("3001234567")
                .fechaNacimiento(LocalDate.of(2000, 1, 1))
                .correo("juan.perez@example.com")
                .clave("admin123")
                .build();

        when(codificadorClavePort.codificar(usuarioCommand.getClave())).thenReturn(claveCodificada);
        when(usuarioRepository.guardarUsuario(any(), eq(claveCodificada))).thenThrow(new ConflictoException(MensajesEnum.USUARIO_YA_EXISTE));

        ConflictoException ex = assertThrows(ConflictoException.class, () -> crearUsuarioUseCase.execute(usuarioCommand));

        assertEquals(MensajesEnum.USUARIO_YA_EXISTE, ex.getMensajesEnum());
        verify(codificadorClavePort).codificar(usuarioCommand.getClave());
        verify(usuarioRepository).guardarUsuario(any(), eq(claveCodificada));
    }
}