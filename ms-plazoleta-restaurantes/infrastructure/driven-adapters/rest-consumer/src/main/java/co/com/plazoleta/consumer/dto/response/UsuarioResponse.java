package co.com.plazoleta.consumer.dto.response;

import co.com.plazoleta.model.usuario.Usuario;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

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
    private RolResponse rol;

    public Usuario convertirADominio() {
        return Usuario.builder()
                .id(id)
                .nombre(nombre)
                .apellido(apellido)
                .documentoIdentidad(documentoIdentidad)
                .celular(celular)
                .fechaNacimiento(fechaNacimiento)
                .correo(correo)
                .rolId(rol.getId())
                .build();
    }
}