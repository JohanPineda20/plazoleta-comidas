package co.com.plazoleta.model.eventos;

import co.com.plazoleta.model.pedido.PedidoEstadoEnum;

import java.time.Instant;

public record CambiarEstadoEvento(
        Long pedidoId,
        Long clienteId,
        String clienteCorreo,
        Instant fecha,
        PedidoEstadoEnum estadoAnterior,
        PedidoEstadoEnum estadoNuevo,
        Long empleadoId,
        String empleadoCorreo,
        String mensaje
) {
}