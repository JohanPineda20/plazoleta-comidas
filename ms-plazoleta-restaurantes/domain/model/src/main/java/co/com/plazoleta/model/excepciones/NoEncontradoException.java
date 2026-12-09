package co.com.plazoleta.model.excepciones;

import co.com.plazoleta.model.enums.MensajesEnum;
import lombok.Getter;

@Getter
public class NoEncontradoException extends RuntimeException {

    private final MensajesEnum mensajesEnum;

    public NoEncontradoException(MensajesEnum mensajesEnum) {
        super(mensajesEnum.getMensaje());
        this.mensajesEnum = mensajesEnum;
    }
}