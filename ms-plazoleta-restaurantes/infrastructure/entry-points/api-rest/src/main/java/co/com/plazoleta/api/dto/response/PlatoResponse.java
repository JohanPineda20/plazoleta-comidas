package co.com.plazoleta.api.dto.response;

import co.com.plazoleta.model.categoria.Categoria;
import co.com.plazoleta.model.plato.PlatoDetalle;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
public class PlatoResponse {
    private Long id;
    private String nombre;
    private BigDecimal precio;
    private String descripcion;
    private String urlImagen;
    private CategoriaInfo categoria;
    private RestauranteInfo restaurante;

    public PlatoResponse(PlatoDetalle platoDetalle) {
        this.id = platoDetalle.getId();
        this.nombre = platoDetalle.getNombre();
        this.precio = platoDetalle.getPrecio();
        this.descripcion = platoDetalle.getDescripcion();
        this.urlImagen = platoDetalle.getUrlImagen();
        this.categoria = new CategoriaInfo(platoDetalle.getCategoria());

        PlatoDetalle.RestauranteInfo restauranteInfo = platoDetalle.getRestaurante();
        if ( restauranteInfo != null) {
            this.restaurante = new RestauranteInfo(restauranteInfo);
            this.restaurante.propietario = new PropietarioInfo(platoDetalle.getRestaurante().getPropietario());
        }
    }

    @Getter
    public static class CategoriaInfo {
        private Long id;
        private String nombre;

        public CategoriaInfo(Categoria categoria) {
            this.id = categoria.getId();
            this.nombre = categoria.getNombre();
        }
    }

    @Getter
    public static class RestauranteInfo {
        private Long id;
        private String nombre;
        private String telefono;
        private PropietarioInfo propietario;

        public RestauranteInfo(PlatoDetalle.RestauranteInfo restauranteInfo) {
            this.id = restauranteInfo.getId();
            this.nombre = restauranteInfo.getNombre();
            this.telefono = restauranteInfo.getTelefono();
            this.propietario = new PropietarioInfo(restauranteInfo.getPropietario());
        }
    }

    @Getter
    public static class PropietarioInfo {
        private Long id;
        private String nombre;
        private String correo;

        public PropietarioInfo(PlatoDetalle.PropietarioInfo propietarioInfo) {
            this.id = propietarioInfo.getId();
            this.nombre = propietarioInfo.getNombre();
            this.correo = propietarioInfo.getCorreo();
        }
    }
}