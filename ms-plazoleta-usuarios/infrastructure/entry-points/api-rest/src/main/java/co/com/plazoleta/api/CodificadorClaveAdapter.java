package co.com.plazoleta.api;

import co.com.plazoleta.model.usuario.gateways.CodificadorClavePort;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class CodificadorClaveAdapter implements CodificadorClavePort {

    private final PasswordEncoder passwordEncoder;

    @Override
    public String codificar(String clave) {
        return passwordEncoder.encode(clave);
    }
}
