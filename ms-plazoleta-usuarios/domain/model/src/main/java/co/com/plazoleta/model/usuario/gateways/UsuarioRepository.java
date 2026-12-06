package co.com.plazoleta.model.usuario.gateways;

import co.com.plazoleta.model.usuario.Usuario;

public interface UsuarioRepository {
    Usuario guardarUsuario(Usuario usuario, String claveCodificada);
}
