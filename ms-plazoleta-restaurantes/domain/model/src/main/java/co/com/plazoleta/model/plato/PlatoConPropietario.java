package co.com.plazoleta.model.plato;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.AutorizacionException;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.Objects;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PlatoConPropietario {
    private Long id;
    private String descripcion;
    private BigDecimal precio;
    private Long propietarioId;
    private Boolean activo;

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

    public void validarPropietario(UsuarioAutenticado usuarioAutenticado) {
        if (!Objects.equals(usuarioAutenticado.getId(), propietarioId)) {
            throw new AutorizacionException(MensajesEnum.ACCESO_DENEGADO);
        }
    }

    public void cambiarEstado() {
        activo = !activo;
    }
}