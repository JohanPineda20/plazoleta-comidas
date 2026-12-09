package co.com.plazoleta.model.usuario;

import co.com.plazoleta.model.rol.Rol;
import co.com.plazoleta.model.rol.RolEnum;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.Period;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Usuario {
    private Long id;
    private String nombre;
    private String apellido;
    private String documentoIdentidad;
    private String celular;
    private LocalDate fechaNacimiento;
    private String correo;
    private Rol rol;

    public Usuario (UsuarioCommand usuarioCommand) {
        this.nombre = usuarioCommand.getNombre().trim();
        this.apellido = usuarioCommand.getApellido().trim();
        this.documentoIdentidad = usuarioCommand.getDocumentoIdentidad();
        this.celular = usuarioCommand.getCelular();
        this.fechaNacimiento = usuarioCommand.getFechaNacimiento();
        this.correo = usuarioCommand.getCorreo().trim().toLowerCase();
        this.rol = new Rol(RolEnum.PROPIETARIO);
    }

    public boolean esMayorDeEdad() {
        int age = Period.between(fechaNacimiento, LocalDate.now()).getYears();
        return age >= 18;
    }
}