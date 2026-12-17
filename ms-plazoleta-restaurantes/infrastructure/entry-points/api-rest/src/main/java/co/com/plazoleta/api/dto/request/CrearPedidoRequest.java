package co.com.plazoleta.api.dto.request;

import co.com.plazoleta.model.pedido.PedidoPlato;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;

import java.util.List;

public record CrearPedidoRequest(

        @NotEmpty(message = "El pedido debe contener al menos un plato")
        List<@Valid PedidoPlatoRequest> platos
) {
        public List<PedidoPlato> mapearADominio() {
            return platos.stream()
                    .map(plato -> new PedidoPlato(plato.platoId(), plato.cantidad()))
                    .toList();
        }
}