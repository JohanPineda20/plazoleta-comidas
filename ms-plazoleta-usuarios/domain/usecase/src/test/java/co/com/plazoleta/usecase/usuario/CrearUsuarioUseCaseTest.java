package co.com.plazoleta.usecase.usuario;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.rol.Rol;
import co.com.plazoleta.model.rol.RolEnum;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.UsuarioCommand;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import co.com.plazoleta.model.usuario.gateways.CodificadorClaveGateway;
import co.com.plazoleta.model.usuario.gateways.RestauranteGateway;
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
    private CodificadorClaveGateway codificadorClaveGateway;

    @Mock
    private AutenticadorGateway autenticadorGateway;

    @Mock
    private RestauranteGateway restauranteGateway;

    @InjectMocks
    private CrearUsuarioUseCase crearUsuarioUseCase;

    @Mock
    private UsuarioAutenticado usuarioAutenticado;

    private final Long usuarioId = 1L;
    private final Long restauranteId = 2L;
    private final String claveCodificada = "e3b0c4493a49852b855";
    private final LocalDate fechaNacimientoMayorEdad = LocalDate.of(2000, 1, 1);

    @Test
    void crearUsuario_usuarioCreadoConExito() {
        var usuarioCommand = crearUsuarioCommand(null, fechaNacimientoMayorEdad);
        var usuario = crearUsuario(RolEnum.PROPIETARIO);
        configurarAutenticacion(RolEnum.ADMINISTRADOR);
        when(codificadorClaveGateway.codificar(usuarioCommand.getClave())).thenReturn(claveCodificada);
        when(usuarioRepository.guardarUsuario(any(), eq(claveCodificada))).thenReturn(usuario);

        var usuarioCreado = crearUsuarioUseCase.execute(usuarioCommand);

        assertEquals(usuario.getId(), usuarioCreado.getId());
        assertEquals(usuario.getRol().getId(), usuarioCreado.getRol().getId());
        verify(autenticadorGateway).obtenerUsuarioAutenticado();
        verify(codificadorClaveGateway).codificar(usuarioCommand.getClave());
        verify(usuarioRepository).guardarUsuario(any(), eq(claveCodificada));
        verifyNoInteractions(restauranteGateway);
    }

    @Test
    void crearUsuario_debeArrojarConflictoException_cuandoUsuarioEsMenorDeEdad() {
        var usuarioCommand = crearUsuarioCommand(null, LocalDate.now().minusYears(1));

        ConflictoException ex = assertThrows(
                ConflictoException.class,
                () -> crearUsuarioUseCase.execute(usuarioCommand)
        );

        assertEquals(MensajesEnum.MAYOR_EDAD, ex.getMensajesEnum());
        verifyNoInteractions(usuarioRepository);
        verifyNoInteractions(codificadorClaveGateway);
        verifyNoInteractions(restauranteGateway);
    }

    @Test
    void crearUsuario_debeArrojarConflictoException_cuandoUsuarioYaExiste() {
        var usuarioCommand = crearUsuarioCommand(null, fechaNacimientoMayorEdad);
        configurarAutenticacion(RolEnum.ADMINISTRADOR);
        when(codificadorClaveGateway.codificar(usuarioCommand.getClave())).thenReturn(claveCodificada);
        when(usuarioRepository.guardarUsuario(any(), eq(claveCodificada))).thenThrow(new ConflictoException(MensajesEnum.USUARIO_YA_EXISTE));

        ConflictoException ex = assertThrows(
                ConflictoException.class,
                () -> crearUsuarioUseCase.execute(usuarioCommand)
        );

        assertEquals(MensajesEnum.USUARIO_YA_EXISTE, ex.getMensajesEnum());
        verify(autenticadorGateway).obtenerUsuarioAutenticado();
        verify(codificadorClaveGateway).codificar(usuarioCommand.getClave());
        verify(usuarioRepository).guardarUsuario(any(), eq(claveCodificada));
        verifyNoInteractions(restauranteGateway);
        verify(usuarioRepository, never()).eliminarUsuarioPorId(anyLong());
    }

    @Test
    void crearUsuario_debeCrearEmpleadoEnRestaurante_cuandoUsuarioTieneRolEmpleado() {
        var usuarioCommand = crearUsuarioCommand(restauranteId, fechaNacimientoMayorEdad);
        var usuario = crearUsuario(RolEnum.EMPLEADO);
        configurarAutenticacion(RolEnum.PROPIETARIO);
        when(codificadorClaveGateway.codificar(usuarioCommand.getClave())).thenReturn(claveCodificada);
        when(usuarioRepository.guardarUsuario(any(), eq(claveCodificada))).thenReturn(usuario);

        var usuarioCreado = crearUsuarioUseCase.execute(usuarioCommand);

        assertEquals(usuario.getId(), usuarioCreado.getId());
        assertEquals(RolEnum.EMPLEADO.getNombre(), usuarioCreado.getRol().getNombre());
        verify(autenticadorGateway).obtenerUsuarioAutenticado();
        verify(codificadorClaveGateway).codificar(usuarioCommand.getClave());
        verify(usuarioRepository).guardarUsuario(any(), eq(claveCodificada));
        verify(restauranteGateway).crearEmpleadoEnRestaurante(usuarioId, restauranteId);
        verify(usuarioRepository, never()).eliminarUsuarioPorId(anyLong());
    }

    @Test
    void execute_debeEliminarUsuario_cuandoFallaCreacionDeEmpleadoEnRestaurante() {
        var usuarioCommand = crearUsuarioCommand(restauranteId, fechaNacimientoMayorEdad);
        var usuario = crearUsuario(RolEnum.EMPLEADO);
        var excepcion = new RuntimeException("Error al crear empleado");
        configurarAutenticacion(RolEnum.PROPIETARIO);
        when(codificadorClaveGateway.codificar(usuarioCommand.getClave())).thenReturn(claveCodificada);
        when(usuarioRepository.guardarUsuario(any(), eq(claveCodificada))).thenReturn(usuario);
        doThrow(excepcion).when(restauranteGateway).crearEmpleadoEnRestaurante(usuarioId, restauranteId);

        var excepcionLanzada = assertThrows(
                RuntimeException.class,
                () -> crearUsuarioUseCase.execute(usuarioCommand)
        );

        assertSame(excepcion, excepcionLanzada);
        verify(usuarioRepository).guardarUsuario(any(), eq(claveCodificada));
        verify(restauranteGateway).crearEmpleadoEnRestaurante(usuarioId, restauranteId);
        verify(usuarioRepository).eliminarUsuarioPorId(usuarioId);
    }

    private UsuarioCommand crearUsuarioCommand(Long restauranteId, LocalDate localDate) {
        return UsuarioCommand.builder()
                .nombre("Juan")
                .apellido("Perez")
                .documentoIdentidad("123456789")
                .celular("3001234567")
                .fechaNacimiento(localDate)
                .correo("juan.perez@example.com")
                .clave("admin123")
                .restauranteId(restauranteId)
                .build();
    }

    private Usuario crearUsuario(RolEnum rol) {
        return Usuario.builder()
                .id(usuarioId)
                .nombre("Juan")
                .documentoIdentidad("123456789")
                .fechaNacimiento(LocalDate.of(2000, 1, 1))
                .correo("juan.perez@example.com")
                .rol(new Rol(rol))
                .build();
    }

    private void configurarAutenticacion(RolEnum rol) {
        when(usuarioAutenticado.getRol()).thenReturn(rol);
        when(autenticadorGateway.obtenerUsuarioAutenticado()).thenReturn(usuarioAutenticado);
    }
}