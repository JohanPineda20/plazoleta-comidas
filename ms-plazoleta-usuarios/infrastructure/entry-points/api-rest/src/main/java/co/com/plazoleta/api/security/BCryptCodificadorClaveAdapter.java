package co.com.plazoleta.api.security;

import co.com.plazoleta.model.usuario.gateways.CodificadorClaveGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BCryptCodificadorClaveAdapter implements CodificadorClaveGateway {

    private final PasswordEncoder passwordEncoder;

    @Override
    public String codificar(String clave) {
        return passwordEncoder.encode(clave);
    }
}
