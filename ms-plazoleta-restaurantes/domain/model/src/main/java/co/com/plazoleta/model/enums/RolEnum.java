package co.com.plazoleta.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum RolEnum {

    ADMINISTRADOR(1L, "Administrador"),
    PROPIETARIO(2L, "Propietario"),
    ;

    private final Long id;
    private final String nombre;
}