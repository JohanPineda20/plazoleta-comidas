package co.com.plazoleta.api.dto.request;

import jakarta.validation.constraints.*;

import java.math.BigDecimal;

public record ActualizarPlatoRequest(

        @Size(min = 6, max = 100, message = "La descripcion debe tener entre 6 y 100 caracteres")
        String descripcion,

        @Positive(message = "El precio debe ser un número positivo")
        BigDecimal precio
) {
}