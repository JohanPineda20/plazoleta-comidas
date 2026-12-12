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
public class PlatoConPropietario {
    private Long id;
    private String descripcion;
    private BigDecimal precio;
    private Long propietarioId;

    public boolean actualizar(String descripcion, BigDecimal precio) {

        boolean hayCambios = false;

        if (descripcion != null) {
            descripcion = descripcion.trim();

            if (!descripcion.equals(this.descripcion)) {
                this.descripcion = descripcion;
                hayCambios = true;
            }
        }

        if (precio != null &&
                precio.compareTo(this.precio) != 0) {
            this.precio = precio;
            hayCambios = true;
        }

        return hayCambios;
    }
}