package co.com.plazoleta.model.usuario;

import co.com.plazoleta.model.enums.RolEnum;
import lombok.*;

import java.time.LocalDate;
import java.util.Objects;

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
    private Long rolId;

    public boolean tieneRol(RolEnum rolEnum) {
        return Objects.equals(rolId, rolEnum.getId());
    }
}