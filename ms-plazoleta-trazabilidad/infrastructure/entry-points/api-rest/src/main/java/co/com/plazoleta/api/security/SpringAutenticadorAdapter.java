package co.com.plazoleta.api.security;

import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SpringAutenticadorAdapter implements AutenticadorGateway {

    @Override
    public UsuarioAutenticado obtenerUsuarioAutenticado() {
        return (UsuarioAutenticado) SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getPrincipal();
    }
}
