package co.com.plazoleta.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum RolEnum {

    ADMINISTRADOR(1L, "Administrador"),
    PROPIETARIO(2L, "Propietario"),
    EMPLEADO(3L, "Empleado"),
    CLIENTE(4L, "Cliente"),
    ;

    private final Long id;
    private final String nombre;

    public static RolEnum buscarPorNombre(String nombre) {
        for (RolEnum rol : values()) {
            if (rol.nombre.equalsIgnoreCase(nombre)) {
                return rol;
            }
        }
        return null;
    }
}