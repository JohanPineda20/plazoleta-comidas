package co.com.plazoleta.api.dto.response;

import co.com.plazoleta.model.restaurante.RestauranteDetalle;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class RestauranteResponse {
    private Long id;
    private String nombre;
    private String nit;
    private String direccion;
    private String telefono;
    private String urlLogo;
    private PropietarioInfo propietario;

    public RestauranteResponse (RestauranteDetalle restaurante) {
        this.id = restaurante.getId();
        this.nombre = restaurante.getNombre();
        this.nit = restaurante.getNit();
        this.direccion = restaurante.getDireccion();
        this.telefono = restaurante.getTelefono();
        this.urlLogo = restaurante.getUrlLogo();
        this.propietario = new PropietarioInfo(restaurante.getPropietario());
    }

    @Getter
    public static class PropietarioInfo {
        private Long id;
        private String nombre;
        private String correo;

        public PropietarioInfo(RestauranteDetalle.PropietarioInfo propietarioInfo) {
            this.id = propietarioInfo.getId();
            this.nombre = propietarioInfo.getNombre();
            this.correo = propietarioInfo.getCorreo();
        }
    }
}