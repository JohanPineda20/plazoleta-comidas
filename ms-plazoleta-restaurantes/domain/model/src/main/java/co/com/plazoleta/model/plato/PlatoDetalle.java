package co.com.plazoleta.model.plato;

import co.com.plazoleta.model.categoria.Categoria;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlatoDetalle {
    private Long id;
    private String nombre;
    private BigDecimal precio;
    private String descripcion;
    private String urlImagen;
    private Categoria categoria;
    private RestauranteInfo restaurante;

    public PlatoDetalle(Plato plato, Categoria categoria, Restaurante restaurante, UsuarioAutenticado usuarioAutenticado) {
        this.id = plato.getId();
        this.nombre = plato.getNombre();
        this.descripcion = plato.getDescripcion();
        this.urlImagen = plato.getUrlImagen();
        this.precio = plato.getPrecio();
        this.categoria = categoria;
        this.restaurante = new RestauranteInfo(restaurante, usuarioAutenticado);
    }

    public PlatoDetalle(Long id, String nombre, String descripcion, String urlImagen,  BigDecimal precio, Categoria categoria) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.descripcion = descripcion;
        this.urlImagen = urlImagen;
        this.categoria = categoria;
    }

    @Getter
    public static class RestauranteInfo {
        private Long id;
        private String nombre;
        private String telefono;
        private PropietarioInfo propietario;

        public RestauranteInfo(Restaurante restaurante, UsuarioAutenticado usuarioAutenticado) {
            this.id = restaurante.getId();
            this.nombre = restaurante.getNombre();
            this.telefono = restaurante.getTelefono();
            this.propietario = new PropietarioInfo(restaurante, usuarioAutenticado);
        }
    }

    @Getter
    public static class PropietarioInfo {
        private Long id;
        private String nombre;
        private String correo;

        public PropietarioInfo (Restaurante restaurante, UsuarioAutenticado usuarioAutenticado) {
            this.id = restaurante.getPropietarioId();
            this.correo = usuarioAutenticado.getCorreo();
        }
    }
}
