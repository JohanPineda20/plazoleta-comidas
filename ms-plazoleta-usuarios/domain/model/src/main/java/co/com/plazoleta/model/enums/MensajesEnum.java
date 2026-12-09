package co.com.plazoleta.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MensajesEnum {

    CAMPOS_INVALIDOS("Los campos ingresados son inválidos"),
    MAYOR_EDAD("El usuario debe ser mayor de edad"),
    USUARIO_YA_EXISTE("El usuario ya se encuentra registrado"),
    USUARIO_NO_ENCONTRADO("El usuario no se encuentra registrado")
    ;

    private final String mensaje;
}