package co.com.plazoleta.jpa.usuario;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.rol.Rol;
import co.com.plazoleta.model.rol.RolEnum;
import co.com.plazoleta.model.usuario.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class UsuarioRepositoryAdapterTest {

    @Mock
    private UsuarioJpaRepository repository;

    @InjectMocks
    private UsuarioRepositoryAdapter adapter;

    private Usuario usuario;
    private final Long usuarioId = 1L;
    private String claveCodificada = "e3b0c4493a49852b855";
    private String correo = "juan.perez@example.com";

    @BeforeEach
    void setUp() {
        usuario = Usuario.builder()
                .nombre("Juan")
                .apellido("Perez")
                .documentoIdentidad("123456789")
                .celular("3001234567")
                .fechaNacimiento(LocalDate.of(2000, 1, 1))
                .correo(correo)
                .rol(new Rol(RolEnum.PROPIETARIO.getId(), RolEnum.PROPIETARIO.getNombre()))
                .build();
    }

    @Test
    void guardarUsuario_usuarioGuardadoConExito() {
        var usuarioEntity = new UsuarioEntity(usuario, claveCodificada);
        usuarioEntity.setId(usuarioId);
        when(repository.saveAndFlush(any(UsuarioEntity.class))).thenReturn(usuarioEntity);

        var usuarioEntityGuardado = adapter.guardarUsuario(usuario, claveCodificada);

        assertEquals(usuarioEntity.getId(), usuarioEntityGuardado.getId());
        verify(repository).saveAndFlush(any(UsuarioEntity.class));
    }

    @Test
    void guardarUsuario_deberiaArrojarConflictoException_cuandoUsuarioYaExiste() {
        when(repository.saveAndFlush(any(UsuarioEntity.class))).thenThrow(DataIntegrityViolationException.class);

        ConflictoException ex = assertThrows(ConflictoException.class, () -> adapter.guardarUsuario(usuario, claveCodificada));

        assertEquals(MensajesEnum.USUARIO_YA_EXISTE, ex.getMensajesEnum());
        verify(repository).saveAndFlush(any(UsuarioEntity.class));
    }

    @Test
    void obtenerUsuarioConRolPorId_obtenerCorrectamente() {
        when(repository.obtenerUsuarioConRolPorIdOCorreo(usuarioId, null))
                .thenReturn(Optional.of(new UsuarioEntity(usuario, claveCodificada)));

        Optional<Usuario> usuarioObtenido = adapter.obtenerUsuarioConRolPorId(usuarioId);

        assertEquals(usuario.getNombre(), usuarioObtenido.get().getNombre());
        verify(repository).obtenerUsuarioConRolPorIdOCorreo(usuarioId, null);
    }

    @Test
    void obtenerUsuarioConRolPorId_obtenerVacio_cuandoUsuarioNoExiste() {
        when(repository.obtenerUsuarioConRolPorIdOCorreo(usuarioId, null))
                .thenReturn(Optional.empty());

        Optional<Usuario> usuarioObtenido = adapter.obtenerUsuarioConRolPorId(usuarioId);

        assertEquals(Optional.empty(), usuarioObtenido);
        verify(repository).obtenerUsuarioConRolPorIdOCorreo(usuarioId, null);
    }

    @Test
    void obtenerUsuarioConRolPorCorreo_obtenerCorrectamente() {
        when(repository.obtenerUsuarioConRolPorIdOCorreo(null, correo))
                .thenReturn(Optional.of(new UsuarioEntity(usuario, claveCodificada)));

        Optional<Usuario> usuarioObtenido = adapter.obtenerUsuarioConRolPorCorreo(correo);

        assertEquals(usuario.getNombre(), usuarioObtenido.get().getNombre());
        verify(repository).obtenerUsuarioConRolPorIdOCorreo(null, correo);
    }

    @Test
    void obtenerUsuarioConRolPorCorreo_obtenerVacio_cuandoUsuarioNoExiste() {
        when(repository.obtenerUsuarioConRolPorIdOCorreo(null, correo))
                .thenReturn(Optional.empty());

        Optional<Usuario> usuarioObtenido = adapter.obtenerUsuarioConRolPorCorreo(correo);

        assertEquals(Optional.empty(), usuarioObtenido);
        verify(repository).obtenerUsuarioConRolPorIdOCorreo(null, correo);
    }
}