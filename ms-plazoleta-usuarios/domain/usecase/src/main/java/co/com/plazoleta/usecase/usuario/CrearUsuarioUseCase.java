package co.com.plazoleta.usecase.usuario;

import co.com.plazoleta.model.rol.RolEnum;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.UsuarioCommand;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import co.com.plazoleta.model.usuario.gateways.CodificadorClaveGateway;
import co.com.plazoleta.model.usuario.gateways.RestauranteGateway;
import co.com.plazoleta.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CrearUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;
    private final CodificadorClaveGateway codificadorClaveGateway;
    private final AutenticadorGateway autenticadorGateway;
    private final RestauranteGateway restauranteGateway;

    public Usuario execute(UsuarioCommand usuarioCommand) {
        var usuarioAutenticado = autenticadorGateway.obtenerUsuarioAutenticado();
        var usuario = new Usuario(usuarioCommand, usuarioAutenticado);

        Usuario usuarioGuardado = usuarioRepository.guardarUsuario(usuario, codificadorClaveGateway.codificar(usuarioCommand.getClave()));

        if (usuarioGuardado.tieneRol(RolEnum.EMPLEADO)) {
            Long usuarioId = usuarioGuardado.getId();
            try {
                restauranteGateway.crearEmpleadoEnRestaurante(usuarioId, usuarioCommand.getRestauranteId());
            } catch (Exception e) {
                usuarioRepository.eliminarUsuarioPorId(usuarioId);
                throw e;
            }
        }

        return usuarioGuardado;
    }
}