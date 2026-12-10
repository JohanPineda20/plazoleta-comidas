package co.com.plazoleta.model.restaurante;

import co.com.plazoleta.model.usuario.Usuario;
import lombok.Getter;

@Getter
public class RestauranteDetalle {
    private Long id;
    private String nombre;
    private String nit;
    private String direccion;
    private String telefono;
    private String urlLogo;
    private PropietarioInfo propietario;

    public RestauranteDetalle(Restaurante restaurante, Usuario usuario) {
        this.id = restaurante.getId();
        this.nombre = restaurante.getNombre();
        this.nit = restaurante.getNit();
        this.direccion = restaurante.getDireccion();
        this.telefono = restaurante.getTelefono();
        this.urlLogo = restaurante.getUrlLogo();
        this.propietario = new PropietarioInfo(usuario);
    }

    @Getter
    public static class PropietarioInfo {
        private Long id;
        private String nombre;
        private String correo;

        public PropietarioInfo(Usuario usuario) {
            this.id = usuario.getId();
            this.nombre = usuario.getNombre();
            this.correo = usuario.getCorreo();
        }
    }
}
