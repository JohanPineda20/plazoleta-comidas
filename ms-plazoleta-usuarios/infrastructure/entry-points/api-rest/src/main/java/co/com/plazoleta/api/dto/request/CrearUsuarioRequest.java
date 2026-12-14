package co.com.plazoleta.api.dto.request;

import co.com.plazoleta.model.usuario.UsuarioCommand;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record CrearUsuarioRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 50, message = "El nombre debe tener entre 2 y 50 caracteres")
        String nombre,

        @NotBlank(message = "El apellido es obligatorio")
        @Size(min = 2, max = 50, message = "El apellido debe tener entre 2 y 50 caracteres")
        String apellido,

        @NotBlank(message = "El documento de identidad es obligatorio")
        @Pattern(
                regexp = "^\\d{6,15}$",
                message = "El documento de identidad debe tener entre 6 y 15 dígitos"
        )
        String documentoIdentidad,

        @NotBlank(message = "El celular es obligatorio")
        @Pattern(
                regexp = "^(\\+\\d{12}|\\d{10})$",
                message = "El celular debe tener minimo 10 y máximo 13 carácteres"
        )
        String celular,

        @NotNull(message = "La fecha de nacimiento es obligatoria")
        @Past(message = "La fecha de nacimiento debe ser una fecha pasada")
        LocalDate fechaNacimiento,

        @NotBlank(message = "El correo electrónico es obligatorio")
        @Email(message = "El correo electrónico no es válido")
        @Size(max = 100, message = "El correo electrónico no debe exceder los 100 caracteres")
        String correo,

        @NotBlank(message = "La clave es obligatoria")
        @Size(min = 8, max = 100, message = "La clave debe tener al menos 8 caracteres y máximo 100")
        String clave,

        @Positive(message = "El ID del restaurante debe ser un número positivo")
        Long restauranteId
) {

    public UsuarioCommand mapearACommand() {
        return UsuarioCommand.builder()
                .nombre(nombre)
                .apellido(apellido)
                .documentoIdentidad(documentoIdentidad)
                .celular(celular)
                .fechaNacimiento(fechaNacimiento)
                .correo(correo)
                .clave(clave)
                .restauranteId(restauranteId)
                .build();
    }
}