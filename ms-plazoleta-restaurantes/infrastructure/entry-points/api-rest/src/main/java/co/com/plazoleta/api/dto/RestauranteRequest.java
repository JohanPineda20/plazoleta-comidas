package co.com.plazoleta.api.dto;

import co.com.plazoleta.model.restaurante.RestauranteCommand;
import jakarta.validation.constraints.*;

public record RestauranteRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
        @Pattern(
                regexp = "^(?=.*\\p{L}).+$",
                message = "El nombre debe contener al menos una letra"
        )
        String nombre,

        @NotBlank(message = "El nit es obligatorio")
        @Pattern(regexp = "^[0-9]+$", message = "El nit debe contener solamente números")
        @Size(min = 6, max = 10, message = "El nit debe tener entre 6 y 10 caracteres")
        String nit,

        @NotBlank(message = "La dirección es obligatoria")
        @Size(min = 6, max = 100, message = "La dirección debe tener entre 6 y 100 caracteres")
        String direccion,

        @NotBlank(message = "El telefono es obligatorio")
        @Pattern(
                regexp = "^(\\+\\d{12}|\\d{10})$",
                message = "El telefono debe tener minimo 10 y máximo 13 carácteres"
        )
        String telefono,

        @NotBlank(message = "La url del logo es obligatorio")
        @Size(max = 255, message = "La url del logo no debe exceder los 255 caracteres")
        String urlLogo,

        @NotNull(message = "El ID del usuario es obligatorio")
        @Positive(message = "El ID del usuario debe ser un número positivo")
        Long usuarioId
) {

    public RestauranteCommand mapearACommand() {
        return RestauranteCommand.builder()
                .nombre(nombre)
                .nit(nit)
                .direccion(direccion)
                .telefono(telefono)
                .urlLogo(urlLogo)
                .usuarioId(usuarioId)
                .build();
    }
}