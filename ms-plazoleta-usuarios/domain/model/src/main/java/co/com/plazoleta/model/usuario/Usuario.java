package co.com.plazoleta.model.usuario;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.AutorizacionException;
import co.com.plazoleta.model.excepciones.ConflictoException;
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
    private String clave;
    private Rol rol;

    public Usuario (UsuarioCommand usuarioCommand, UsuarioAutenticado usuarioAutenticado) {
        this.nombre = usuarioCommand.getNombre().trim();
        this.apellido = usuarioCommand.getApellido().trim();
        this.documentoIdentidad = usuarioCommand.getDocumentoIdentidad();
        this.celular = usuarioCommand.getCelular();
        this.fechaNacimiento = usuarioCommand.getFechaNacimiento();
        this.correo = usuarioCommand.getCorreo().trim().toLowerCase();
        validarRol(usuarioAutenticado, usuarioCommand.getRestauranteId());
        validarEdad();
    }

    public boolean tieneRol(RolEnum rolEnum) {
        return rolEnum != null && this.rol != null && this.rol.getId().equals(rolEnum.getId());
    }

    private void validarRol(UsuarioAutenticado usuarioAutenticado, Long restauranteId) {
        RolEnum rolEnum = usuarioAutenticado != null ? usuarioAutenticado.getRol() : null;

        this.rol = switch (rolEnum) {
            case ADMINISTRADOR -> {
                if (restauranteId != null) {
                    throw new AutorizacionException(MensajesEnum.ACCESO_DENEGADO);
                }
                yield new Rol(RolEnum.PROPIETARIO);
            }

            case PROPIETARIO -> {
                if (restauranteId == null) {
                    throw new ConflictoException(MensajesEnum.RESTAURANTE_ID_OBLIGATORIO);
                }
                yield new Rol(RolEnum.EMPLEADO);
            }

            case null -> {
                if (restauranteId != null) {
                    throw new AutorizacionException(MensajesEnum.ACCESO_DENEGADO);
                }
                yield new Rol(RolEnum.CLIENTE);
            }

            default -> throw new AutorizacionException(MensajesEnum.ACCESO_DENEGADO);
        };
    }

    private void validarEdad() {
        int age = Period.between(fechaNacimiento, LocalDate.now()).getYears();
        if (age < 18) {
            throw new ConflictoException(MensajesEnum.MAYOR_EDAD);
        }
    }
}