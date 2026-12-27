package co.com.plazoleta.jpa.pedido;

import co.com.plazoleta.jpa.categoria.CategoriaEntity;
import co.com.plazoleta.jpa.restaurante.RestauranteEntity;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoEstadoEnum;
import co.com.plazoleta.model.pedido.PedidoPlato;
import co.com.plazoleta.model.plato.Plato;
import co.com.plazoleta.model.plato.PlatoDetalle;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "pedidos")
public class PedidoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, updatable = false)
    private Instant fecha;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private PedidoEstadoEnum estado;

    @Column(length = 6)
    private String pin;

    @Column(nullable = false, updatable = false)
    private Long clienteId;

    private Long empleadoId;

    private Instant fechaEntrega;

    @Version
    private Long version;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false, updatable = false)
    private RestauranteEntity restaurante;

    @OneToMany(mappedBy = "pedido", cascade = CascadeType.ALL)
    private List<PedidoPlatoEntity> platos = new ArrayList<>();

    public PedidoEntity(Pedido pedido, RestauranteEntity restaurante) {
        this.fecha = pedido.getFecha();
        this.estado = pedido.getEstado();
        this.clienteId = pedido.getClienteId();
        this.restaurante = restaurante;
    }

    public void agregarPlato(PedidoPlatoEntity pedidoPlato) {
        platos.add(pedidoPlato);
        pedidoPlato.setPedido(this);
    }

    public Pedido convertirADominio() {
        List<PedidoPlato> pedidoPlatos = platos.stream()
                .map(PedidoPlatoEntity::convertirADominio)
                .toList();
        return new Pedido(id, estado, fecha, pedidoPlatos,
                restaurante.getId(), empleadoId, clienteId);
    }

    public Pedido convertirADominio(Map<Long, List<PedidoPlato>> pedidoPlatosMap) {
        return new Pedido(id, estado, fecha, pedidoPlatosMap.getOrDefault(id, List.of()),
                restaurante.getId(), empleadoId, clienteId);
    }

    public Pedido convertirADominioSinPlatos() {
        return new Pedido(id, estado, fecha, pin,
                restaurante.getId(), empleadoId, clienteId);
    }
}