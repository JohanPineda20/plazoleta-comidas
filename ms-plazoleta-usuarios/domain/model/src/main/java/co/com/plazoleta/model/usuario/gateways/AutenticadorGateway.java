package co.com.plazoleta.model.usuario.gateways;

public interface AutenticadorGateway {
    String generarSesion(String correo, String clave);
}
