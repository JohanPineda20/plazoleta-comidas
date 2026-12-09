package co.com.plazoleta.api.dto;

import co.com.plazoleta.model.usuario.Usuario;
import lombok.*;

@Getter
@Setter
public class UsuarioResponse {
    private Long id;
    private String nombre;
    private String apellido;
    private String celular;
    private String correo;

    public UsuarioResponse(Usuario usuario) {
        this.id = usuario.getId();
        this.nombre = usuario.getNombre();
        this.apellido = usuario.getApellido();
        this.celular = usuario.getCelular();
        this.correo = usuario.getCorreo();
    }
}