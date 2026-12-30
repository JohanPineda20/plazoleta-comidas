package co.com.plazoleta.api.dto.request;

import co.com.plazoleta.model.enums.PedidoEstadoEnum;
import co.com.plazoleta.model.trazabilidad.Trazabilidad;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.time.Instant;

public record RegistrarTrazabilidadRequest(

        @NotNull(message = "El id del pedido no puede ser nulo")
        @Positive(message = "El id del pedido debe ser un número positivo")
        Long pedidoId,

        @NotNull(message = "El id del cliente no puede ser nulo")
        @Positive(message = "El id del cliente debe ser un número positivo")
        Long clienteId,

        @Email(message = "El correo del cliente debe ser un correo válido")
        String clienteCorreo,

        @NotNull(message = "La fecha no puede ser nula")
        Instant fecha,

        PedidoEstadoEnum estadoAnterior,

        @NotNull(message = "El estado nuevo no puede estar vacío")
        PedidoEstadoEnum estadoNuevo,

        @Positive(message = "El id del empleado debe ser un número positivo")
        Long empleadoId,

        @Email(message = "El correo del empleado debe ser un correo válido")
        String empleadoCorreo
) {
        public Trazabilidad convertirADominio() {
            return new Trazabilidad(
                    pedidoId,
                    clienteId,
                    clienteCorreo,
                    fecha,
                    estadoAnterior,
                    estadoNuevo,
                    empleadoId,
                    empleadoCorreo
            );
        }
}