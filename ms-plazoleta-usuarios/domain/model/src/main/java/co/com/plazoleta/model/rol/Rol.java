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

    public Rol (RolEnum rolEnum) {
        this.id = rolEnum.getId();
        this.nombre = rolEnum.getNombre();
    }
}