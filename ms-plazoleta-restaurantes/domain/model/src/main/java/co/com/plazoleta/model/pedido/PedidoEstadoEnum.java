package co.com.plazoleta.model.pedido;

import java.util.Set;

public enum PedidoEstadoEnum {
    PENDIENTE,
    EN_PREPARACION,
    LISTO,
    ENTREGADO,
    CANCELADO,
    ;

    public static Set<PedidoEstadoEnum> estadosEnProceso() {
        return Set.of(PENDIENTE, EN_PREPARACION, LISTO);
    }
}
