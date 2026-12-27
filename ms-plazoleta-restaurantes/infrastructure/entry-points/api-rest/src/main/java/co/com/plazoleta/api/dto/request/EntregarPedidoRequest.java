package co.com.plazoleta.api.dto.request;

import jakarta.validation.constraints.NotBlank;

public record EntregarPedidoRequest(
        @NotBlank(message = "El pin no puede estar vacío")
        String pin
) {
}