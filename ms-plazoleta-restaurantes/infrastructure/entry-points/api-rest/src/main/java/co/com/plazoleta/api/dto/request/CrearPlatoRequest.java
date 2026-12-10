package co.com.plazoleta.api.dto.request;

import co.com.plazoleta.model.plato.Plato;
import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record CrearPlatoRequest(

        @NotBlank(message = "El nombre es obligatorio")
        @Size(min = 2, max = 100, message = "El nombre debe tener entre 2 y 100 caracteres")
        @Pattern(
                regexp = "^(?=.*\\p{L}).+$",
                message = "El nombre debe contener al menos una letra"
        )
        String nombre,

        @NotBlank(message = "La descripcion es obligatoria")
        @Size(min = 6, max = 100, message = "La descripcion debe tener entre 6 y 100 caracteres")
        String descripcion,

        @NotBlank(message = "La url de la imagen es obligatorio")
        @Size(max = 255, message = "La url de la imagen no debe exceder los 255 caracteres")
        String urlImagen,

        @NotNull(message = "El precio es obligatorio")
        @Positive(message = "El precio debe ser un número positivo")
        BigDecimal precio,

        @NotNull(message = "El ID de la categoria es obligatorio")
        @Positive(message = "El ID de la categoria debe ser un número positivo")
        Long categoriaId
) {
        public Plato mapearADominio(Long restauranteId) {
            return new Plato(nombre, descripcion, urlImagen, precio, categoriaId, restauranteId);
        }
}