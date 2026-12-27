package co.com.plazoleta.api.security;

import co.com.plazoleta.model.pedido.gateways.GeneradorPinGateway;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;

@Component
public class GeneradorPinAdapter implements GeneradorPinGateway {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final String CARACTERES_PERMITIDOS = "0123456789ABCDEFGHJKMNPQRSTUVWXYZ";
    private static final int PIN_LONGITUD = 6;

    @Override
    public String generar() {
        StringBuilder pin = new StringBuilder(PIN_LONGITUD);
        for (int i = 0; i < PIN_LONGITUD; i++) {
            int indiceAleatorio = SECURE_RANDOM.nextInt(CARACTERES_PERMITIDOS.length());
            pin.append(CARACTERES_PERMITIDOS.charAt(indiceAleatorio));
        }
        return pin.toString();
    }
}