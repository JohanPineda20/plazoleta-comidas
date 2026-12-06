package co.com.plazoleta.jpa.usuario;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.rol.Rol;
import co.com.plazoleta.model.rol.RolEnum;
import co.com.plazoleta.model.usuario.Usuario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.time.LocalDate;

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

    @Test
    void guardarUsuario_usuarioGuardadoConExito() {
        var claveCodificada = "e3b0c4493a49852b855";
        var usuario = Usuario.builder()
                .nombre("Juan")
                .apellido("Perez")
                .documentoIdentidad("123456789")
                .celular("3001234567")
                .fechaNacimiento(LocalDate.of(2000, 1, 1))
                .correo("juan.perez@example.com")
                .rol(new Rol(RolEnum.PROPIETARIO.getId(), RolEnum.PROPIETARIO.getNombre()))
                .build();
        var usuarioEntity = new UsuarioEntity(usuario, claveCodificada);
        usuarioEntity.setId(1L);
        when(repository.save(any(UsuarioEntity.class))).thenReturn(usuarioEntity);

        var usuarioEntityGuardado = adapter.guardarUsuario(usuario, claveCodificada);

        assertEquals(usuarioEntity.getId(), usuarioEntityGuardado.getId());
        verify(repository).save(any(UsuarioEntity.class));
    }

    @Test
    void guardarUsuario_deberiaArrojarConflictoException_cuandoUsuarioYaExiste() {
        var claveCodificada = "e3b0c4493a49852b855";
        var usuario = Usuario.builder()
                .nombre("Juan")
                .apellido("Perez")
                .documentoIdentidad("123456789")
                .celular("3001234567")
                .fechaNacimiento(LocalDate.of(2000, 1, 1))
                .correo("juan.perez@example.com")
                .rol(new Rol(RolEnum.PROPIETARIO.getId(), RolEnum.PROPIETARIO.getNombre()))
                .build();
        var usuarioEntity = new UsuarioEntity(usuario, claveCodificada);
        usuarioEntity.setId(1L);
        when(repository.save(any(UsuarioEntity.class))).thenThrow(DataIntegrityViolationException.class);

        ConflictoException ex = assertThrows(ConflictoException.class, () -> adapter.guardarUsuario(usuario, claveCodificada));

        assertEquals(MensajesEnum.USUARIO_YA_EXISTE, ex.getMensajesEnum());
        verify(repository).save(any(UsuarioEntity.class));
    }
}