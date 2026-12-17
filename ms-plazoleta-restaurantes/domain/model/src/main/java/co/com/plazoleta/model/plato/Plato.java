package co.com.plazoleta.model.plato;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Plato {
    private Long id;
    private String nombre;
    private String descripcion;
    private String urlImagen;
    private BigDecimal precio;
    private Boolean activo;
    private Long categoriaId;
    private Long restauranteId;

    public Plato(String nombre, String descripcion, String urlImagen,
                 BigDecimal precio, Long categoriaId, Long restauranteId) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.urlImagen = urlImagen;
        this.precio = precio;
        this.categoriaId = categoriaId;
        this.restauranteId = restauranteId;
        this.activo = true;
    }

    public Plato(Long id, String nombre, String descripcion, String urlImagen,
                 BigDecimal precio, boolean activo, Long restauranteId) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precio = precio;
        this.urlImagen = urlImagen;
        this.activo = activo;
        this.restauranteId = restauranteId;
    }

    public boolean perteneceARestaurante(Long restauranteId) {
        return this.restauranteId.equals(restauranteId);
    }
}