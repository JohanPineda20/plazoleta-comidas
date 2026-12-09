package co.com.plazoleta.api.dto;

import co.com.plazoleta.model.rol.Rol;
import co.com.plazoleta.model.usuario.Usuario;
import lombok.*;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class UsuarioResponse {
    private Long id;
    private String nombre;
    private String apellido;
    private String documentoIdentidad;
    private String celular;
    private LocalDate fechaNacimiento;
    private String correo;
    private Rol rol;

    public UsuarioResponse(Usuario usuario) {
        this.id = usuario.getId();
        this.nombre = usuario.getNombre();
        this.apellido = usuario.getApellido();
        this.documentoIdentidad = usuario.getDocumentoIdentidad();
        this.celular = usuario.getCelular();
        this.fechaNacimiento = usuario.getFechaNacimiento();
        this.correo = usuario.getCorreo();
        this.rol = usuario.getRol();
    }
}