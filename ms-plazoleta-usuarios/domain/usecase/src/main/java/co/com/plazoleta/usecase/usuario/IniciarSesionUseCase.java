package co.com.plazoleta.usecase.usuario;

import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class IniciarSesionUseCase {

    private final AutenticadorGateway authenticatorPort;

    public String execute(String correo, String clave) {
        return authenticatorPort.generarSesion(correo.trim().toLowerCase(), clave);
    }
}