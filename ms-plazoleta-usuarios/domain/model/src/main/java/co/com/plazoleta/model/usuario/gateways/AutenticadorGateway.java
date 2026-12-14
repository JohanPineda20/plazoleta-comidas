package co.com.plazoleta.model.usuario.gateways;

import co.com.plazoleta.model.usuario.UsuarioAutenticado;

public interface AutenticadorGateway {
    String generarSesion(String correo, String clave);
    UsuarioAutenticado obtenerUsuarioAutenticado();
}
