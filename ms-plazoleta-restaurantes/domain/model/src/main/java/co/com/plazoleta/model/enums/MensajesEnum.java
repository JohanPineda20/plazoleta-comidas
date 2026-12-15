package co.com.plazoleta.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MensajesEnum {

    CAMPOS_INVALIDOS("Los campos ingresados son inválidos"),
    ERROR_SERVICIO_EXTERNO("Servicio no disponible temporalmente"),
    AUTENTICACION_FALLIDA("El token es inválido"),
    ACCESO_DENEGADO("No tiene permisos para acceder a este recurso"),

    // USUARIOS
    USUARIO_NO_ENCONTRADO("El usuario no se encuentra registrado"),
    USUARIO_NO_ES_PROPIETARIO("El usuario debe ser propietario"),

    //RESTAURANTES
    PROPIETARIO_YA_TIENE_RESTAURANTE("El propietario ya tiene un restaurante registrado"),
    RESTAURANTE_YA_EXISTE("El restaurante ya se encuentra registrado"),
    RESTAURANTE_NO_ENCONTRADO("El restaurante no se encuentra registrado"),
    EMPLEADO_YA_EXISTE("El empleado ya se encuentra registrado en un restaurante"),

    //PLATOS
    PLATO_YA_EXISTE("El plato ya se encuentra registrado"),
    PLATO_NO_ENCONTRADO("El plato no se encuentra registrado"),
    PLATO_YA_FUE_ACTUALIZADO("El plato ya fue actualizado por otro usuario, intente nuevamente"),

    //CATEGORIAS
    CATEGORIA_NO_ENCONTRADA("La categoría no se encuentra registrada"),
    ;

    private final String mensaje;
}