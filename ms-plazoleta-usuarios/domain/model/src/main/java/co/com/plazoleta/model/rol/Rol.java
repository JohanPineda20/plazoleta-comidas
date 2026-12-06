package co.com.plazoleta.model.rol;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
public class Rol {
    private Long id;
    private String nombre;

    public static Rol crearRoleDesdeEnum(RolEnum rolEnum) {
        return Rol.builder()
                .id(rolEnum.getId())
                .nombre(rolEnum.getNombre())
                .build();
    }
}
