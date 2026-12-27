package co.com.plazoleta.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MensajesEnum {

    CAMPOS_INVALIDOS("Los campos ingresados son inválidos"),
    ERROR_SERVICIO_EXTERNO("Error en el servicio externo"),
    AUTENTICACION_FALLIDA("El token es inválido"),
    ;

    private final String mensaje;
}