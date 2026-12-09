package co.com.plazoleta.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MensajesEnum {

    CAMPOS_INVALIDOS("Los campos ingresados son inválidos"),
    ERROR_SERVICIO_EXTERNO("Servicio no disponible temporalmente"),
    USUARIO_NO_ENCONTRADO("El usuario no se encuentra registrado"),
    USUARIO_NO_ES_PROPIETARIO("El usuario debe ser propietario"),
    PROPIETARIO_YA_TIENE_RESTAURANTE("El propietario ya tiene un restaurante registrado"),
    RESTAURANTE_YA_EXISTE("El restaurante ya se encuentra registrado"),
    ;

    private final String mensaje;
}