package co.com.plazoleta.model.excepciones;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class ServicioExternoException extends RuntimeException {

    private final int estado;
    private final String codigo;
    private final String descripcion;

    public ServicioExternoException(int estado, String codigo, String descripcion) {
        super(descripcion);
        this.estado = estado;
        this.codigo = codigo;
        this.descripcion = descripcion;
    }
}