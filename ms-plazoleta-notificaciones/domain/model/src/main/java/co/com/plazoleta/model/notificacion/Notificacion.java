package co.com.plazoleta.model.notificacion;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class Notificacion {
    private String telefono;
    private String mensaje;
}