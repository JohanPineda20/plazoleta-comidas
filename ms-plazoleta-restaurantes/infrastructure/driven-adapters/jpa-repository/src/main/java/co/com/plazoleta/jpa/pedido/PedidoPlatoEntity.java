package co.com.plazoleta.jpa.pedido;

import co.com.plazoleta.jpa.plato.PlatoEntity;
import co.com.plazoleta.model.pedido.PedidoPlato;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "pedido_platos")
public class PedidoPlatoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, updatable = false)
    private Integer cantidad;

    @Column(nullable = false, updatable = false)
    private BigDecimal precio;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false, updatable = false)
    private PedidoEntity pedido;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false, updatable = false)
    private PlatoEntity plato;

    public PedidoPlatoEntity(PedidoPlato pedidoPlato, PlatoEntity plato) {
        this.cantidad = pedidoPlato.getCantidad();
        this.precio = pedidoPlato.getPrecio();
        this.plato = plato;
    }

    public PedidoPlato convertirADominio() {
        return new PedidoPlato(id, cantidad, precio, plato.getId(), pedido.getId());
    }
}
