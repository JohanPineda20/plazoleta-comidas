package co.com.plazoleta.model.excepciones;

import co.com.plazoleta.model.enums.MensajesEnum;
import lombok.Getter;

import java.util.List;

@Getter
public class CamposInvalidosException extends RuntimeException {

    private final MensajesEnum mensajesEnum;
    private final List<String> campos;

    public CamposInvalidosException(MensajesEnum mensajesEnum, List<String> campos) {
        super(mensajesEnum.getMensaje());
        this.mensajesEnum = mensajesEnum;
        this.campos = campos;
    }
}