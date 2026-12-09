package co.com.plazoleta.api.dto;

import co.com.plazoleta.model.restaurante.Restaurante;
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
    private UsuarioResponse usuario;

    public RestauranteResponse (Restaurante restaurante) {
        this.id = restaurante.getId();
        this.nombre = restaurante.getNombre();
        this.nit = restaurante.getNit();
        this.direccion = restaurante.getDireccion();
        this.telefono = restaurante.getTelefono();
        this.urlLogo = restaurante.getUrlLogo();
        this.usuario = new UsuarioResponse(restaurante.getPropietario());
    }
}