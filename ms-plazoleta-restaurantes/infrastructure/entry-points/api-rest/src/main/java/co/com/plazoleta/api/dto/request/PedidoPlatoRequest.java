package co.com.plazoleta.api.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record PedidoPlatoRequest(
        @NotNull(message = "El id del plato es requerido")
        @Positive(message = "El id del plato debe ser un número positivo")
        Long platoId,

        @NotNull(message = "La cantidad del plato es requerida")
        @Size(min = 1, max = 100, message = "La cantidad del plato debe estar entre 1 y 100")
        Integer cantidad
) {
}