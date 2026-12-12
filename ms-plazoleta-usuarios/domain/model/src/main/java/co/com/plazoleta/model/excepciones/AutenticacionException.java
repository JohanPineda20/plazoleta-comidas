package co.com.plazoleta.model.excepciones;

import co.com.plazoleta.model.enums.MensajesEnum;
import lombok.Getter;

@Getter
public class AutenticacionException extends RuntimeException {

    private final MensajesEnum mensajesEnum;

    public AutenticacionException(MensajesEnum mensajesEnum) {
        super(mensajesEnum.getMensaje());
        this.mensajesEnum = mensajesEnum;
    }
}