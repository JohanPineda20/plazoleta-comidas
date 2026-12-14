package co.com.plazoleta.api.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;


public record CrearEmpleadoRequest(

        @NotNull(message = "El ID del empleado es obligatorio")
        @Positive(message = "El ID del empleado debe ser un número positivo")
        Long empleadoId
) {
}