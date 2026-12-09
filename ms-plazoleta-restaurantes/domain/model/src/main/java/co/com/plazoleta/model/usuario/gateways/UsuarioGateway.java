package co.com.plazoleta.model.usuario.gateways;

import co.com.plazoleta.model.usuario.Usuario;

import java.util.Optional;

public interface UsuarioGateway {
    Optional<Usuario> obtenerUsuarioPorId(Long usuarioId);
}
