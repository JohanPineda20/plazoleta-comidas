package co.com.plazoleta.api.dto.request;

import co.com.plazoleta.model.notificacion.Notificacion;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public record EnviarNotificacionRequest(
        @NotBlank(message = "El telefono es obligatorio")
        @Pattern(
                regexp = "^(\\+\\d{12}|\\d{10})$",
                message = "El telefono debe tener minimo 10 y máximo 13 carácteres"
        )
        String telefono,

        @NotBlank(message = "El mensaje es obligatorio")
        @Size(min = 1, max = 160, message = "El mensaje debe tener entre 1 y 160 caracteres")
        String mensaje
) {

    public Notificacion mapearADominio() {
        return new Notificacion(telefono, mensaje);
    }
}