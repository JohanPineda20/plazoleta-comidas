package co.com.plazoleta.model.restaurante;

import co.com.plazoleta.model.usuario.Usuario;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
@Builder(toBuilder = true)
public class Restaurante {
    private Long id;
    private String nombre;
    private String nit;
    private String direccion;
    private String telefono;
    private String urlLogo;
    private Usuario propietario;

    public Restaurante(RestauranteCommand restauranteCommand, Usuario propietario) {
        this.nombre = restauranteCommand.getNombre().trim();
        this.nit = restauranteCommand.getNit();
        this.direccion = restauranteCommand.getDireccion().trim();
        this.telefono = restauranteCommand.getTelefono();
        this.urlLogo = restauranteCommand.getUrlLogo().trim();
        this.propietario = propietario;
    }
}
