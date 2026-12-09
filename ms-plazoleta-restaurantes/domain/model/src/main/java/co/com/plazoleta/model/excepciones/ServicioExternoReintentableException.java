package co.com.plazoleta.model.excepciones;

import lombok.Builder;
import lombok.Getter;

@Getter
public class ServicioExternoReintentableException extends ServicioExternoException {

    @Builder(builderMethodName = "reintentableBuilder")
    public ServicioExternoReintentableException(int estado, String codigo, String descripcion) {
        super(estado, codigo, descripcion, null);
    }
}