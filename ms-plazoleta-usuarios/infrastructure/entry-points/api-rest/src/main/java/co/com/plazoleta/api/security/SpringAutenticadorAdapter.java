package co.com.plazoleta.api.security;

import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class SpringAutenticadorAdapter implements AutenticadorGateway {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    @Override
    public String generarSesion(String correo, String clave) {
        Authentication auth = authenticationManager.authenticate(new UsernamePasswordAuthenticationToken(correo, clave));
        UserDetailsImpl userDetails = (UserDetailsImpl) auth.getPrincipal();
        return jwtService.generarToken(userDetails.getUsuario());
    }

    @Override
    public UsuarioAutenticado obtenerUsuarioAutenticado() {
        Authentication authentication = SecurityContextHolder
                .getContext()
                .getAuthentication();

        if (authentication == null || authentication instanceof AnonymousAuthenticationToken
                || !authentication.isAuthenticated()) {
            return null;
        }

        return (UsuarioAutenticado) authentication.getPrincipal();
    }
}
