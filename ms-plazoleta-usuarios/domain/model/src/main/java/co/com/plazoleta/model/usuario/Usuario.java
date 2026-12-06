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

    public static Usuario crearUsuarioDesdeComando(UsuarioCommand usuarioCommand) {
        return Usuario.builder()
                .nombre(usuarioCommand.getNombre().trim())
                .apellido(usuarioCommand.getApellido().trim())
                .documentoIdentidad(usuarioCommand.getDocumentoIdentidad())
                .celular(usuarioCommand.getCelular())
                .fechaNacimiento(usuarioCommand.getFechaNacimiento())
                .correo(usuarioCommand.getCorreo().trim().toLowerCase())
                .rol(Rol.crearRoleDesdeEnum(RolEnum.PROPIETARIO))
                .build();
    }

    public boolean esMayorDeEdad() {
        int age = Period.between(fechaNacimiento, LocalDate.now()).getYears();
        return age >= 18;
    }
}