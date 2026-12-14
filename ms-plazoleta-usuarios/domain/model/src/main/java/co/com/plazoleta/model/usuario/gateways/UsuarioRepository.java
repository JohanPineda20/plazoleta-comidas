package co.com.plazoleta.model.usuario.gateways;

import co.com.plazoleta.model.usuario.Usuario;

import java.util.Optional;

public interface UsuarioRepository {
    Usuario guardarUsuario(Usuario usuario, String claveCodificada);
    Optional<Usuario> obtenerUsuarioConRolPorId(Long id);
    Optional<Usuario> obtenerUsuarioConRolPorCorreo(String correo);
    void eliminarUsuarioPorId(Long id);
}