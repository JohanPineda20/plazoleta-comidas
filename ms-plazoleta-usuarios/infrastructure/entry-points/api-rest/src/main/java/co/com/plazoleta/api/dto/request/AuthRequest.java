package co.com.plazoleta.api.dto.request;

import jakarta.validation.constraints.*;

public record AuthRequest(

        @NotBlank(message = "El correo electrónico es obligatorio")
        @Email(message = "El correo electrónico no es válido")
        @Size(max = 100, message = "El correo electrónico no debe exceder los 100 caracteres")
        String correo,

        @NotBlank(message = "La clave es obligatoria")
        @Size(min = 8, max = 100, message = "La clave debe tener al menos 8 caracteres y máximo 100")
        String clave
) {
}