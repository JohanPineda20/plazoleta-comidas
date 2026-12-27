package co.com.plazoleta.model.eventos;

public record CancelarPedidoRechazadoEvento(
        Long usuarioId,
        String mensaje
) {
}
