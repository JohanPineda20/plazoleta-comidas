package co.com.plazoleta.api.security;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.CamposInvalidosException;
import co.com.plazoleta.model.pedido.gateways.GeneradorPinGateway;
import org.springframework.stereotype.Component;

import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.List;

@Component
public class GeneradorPinAdapter implements GeneradorPinGateway {

    private static final SecureRandom SECURE_RANDOM = new SecureRandom();
    private static final String CARACTERES_PERMITIDOS = "0123456789ABCDEFGHJKMNPQRSTUVWXYZ";
    private static final int PIN_LONGITUD = 6;
    private static final String PIN_LONGITUD_INVALIDA = "El pin debe tener una longitud de " + PIN_LONGITUD + " caracteres";
    private static final String PIN_CARACTERES_INVALIDOS = "El pin contiene caracteres no permitidos";

    @Override
    public String generar() {
        StringBuilder pin = new StringBuilder(PIN_LONGITUD);
        for (int i = 0; i < PIN_LONGITUD; i++) {
            int indiceAleatorio = SECURE_RANDOM.nextInt(CARACTERES_PERMITIDOS.length());
            pin.append(CARACTERES_PERMITIDOS.charAt(indiceAleatorio));
        }
        return pin.toString();
    }

    @Override
    public void validar(String pin) {
        List<String> errores = new ArrayList<>();

        if (pin == null || pin.length() != PIN_LONGITUD) {
            errores.add(PIN_LONGITUD_INVALIDA);
        }

        if (pin != null) {
            for (char c : pin.toCharArray()) {
                if (CARACTERES_PERMITIDOS.indexOf(c) == -1) {
                    errores.add(PIN_CARACTERES_INVALIDOS);
                    break;
                }
            }
        }

        if (!errores.isEmpty()) {
            throw new CamposInvalidosException(MensajesEnum.CAMPOS_INVALIDOS, errores);
        }
    }
}