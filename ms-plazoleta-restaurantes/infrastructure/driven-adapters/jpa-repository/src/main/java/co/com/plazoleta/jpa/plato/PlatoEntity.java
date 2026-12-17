package co.com.plazoleta.jpa.plato;

import co.com.plazoleta.jpa.categoria.CategoriaEntity;
import co.com.plazoleta.jpa.restaurante.RestauranteEntity;
import co.com.plazoleta.model.plato.Plato;
import co.com.plazoleta.model.plato.PlatoDetalle;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "platos")
@Entity
public class PlatoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 100)
    private String nombre;

    @Column(nullable = false, length = 100)
    private String descripcion;

    @Column(nullable = false)
    private String urlImagen;

    @Column(nullable = false)
    private BigDecimal precio;

    @Column(nullable = false, columnDefinition = "BOOLEAN DEFAULT TRUE")
    private Boolean activo;

    @Version
    private Long version;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false, updatable = false)
    private CategoriaEntity categoria;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false, updatable = false)
    private RestauranteEntity restaurante;

    public PlatoEntity(Plato plato, CategoriaEntity categoria, RestauranteEntity restaurante) {
        this.nombre = plato.getNombre();
        this.descripcion = plato.getDescripcion();
        this.urlImagen = plato.getUrlImagen();
        this.precio = plato.getPrecio();
        this.activo = plato.getActivo();
        this.categoria = categoria;
        this.restaurante = restaurante;
    }

    public Plato convertirADominio() {
        return new Plato(id, nombre, descripcion, urlImagen, precio, activo, restaurante.getId());
    }

    public PlatoDetalle convertirAPlatoDetalle() {
        return new PlatoDetalle(id, nombre, descripcion, urlImagen, precio, categoria.convertirADominio());
    }
}