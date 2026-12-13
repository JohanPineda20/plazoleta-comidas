package co.com.plazoleta.usecase.usuario;

import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class IniciarSesionUseCase {

    private final AutenticadorGateway autenticadorGateway;

    public String execute(String correo, String clave) {
        return autenticadorGateway.generarSesion(correo.trim().toLowerCase(), clave);
    }
}