package co.com.plazoleta.model.excepciones;

import co.com.plazoleta.model.enums.MensajesEnum;
import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ServicioExternoException extends RuntimeException {

    private final int estado;
    private final String codigo;
    private final String descripcion;
    private final List<String> campos;

    public ServicioExternoException(int estado, String codigo, String descripcion, List<String> campos) {
        super(descripcion);
        this.estado = estado;
        this.codigo = codigo;
        this.descripcion = descripcion;
        this.campos = campos;
    }

    public ServicioExternoException(int estado, MensajesEnum mensajesEnum) {
        super(mensajesEnum.getMensaje());
        this.estado = estado;
        this.codigo = mensajesEnum.name();
        this.descripcion = mensajesEnum.getMensaje();
        this.campos = null;
    }
}