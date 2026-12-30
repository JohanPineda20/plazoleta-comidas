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
    EMPLEADO_SIN_RESTAURANTE("El empleado no se encuentra registrado en ningún restaurante"),
    PROPIETARION_SIN_RESTAURANTE("El propietario no se encuentra registrado en ningún restaurante"),

    //PLATOS
    PLATO_YA_EXISTE("El plato ya se encuentra registrado"),
    PLATO_NO_ENCONTRADO("El plato no se encuentra registrado"),
    PLATO_YA_FUE_ACTUALIZADO("El plato ya fue actualizado por otro usuario, intente nuevamente"),

    //CATEGORIAS
    CATEGORIA_NO_ENCONTRADA("La categoría no se encuentra registrada"),

    //PEDIDOS
    PLATO_DUPLICADO_EN_PEDIDO("No se puede agregar el mismo plato más de una vez en un pedido"),
    CLIENTE_YA_TIENE_PEDIDO_EN_PROCESO("El cliente ya tiene un pedido en proceso en este restaurante"),
    PLATO_NO_PERTENECE_RESTAURANTE("El plato no pertenece al restaurante"),
    PLATO_INACTIVO("El plato se encuentra inactivo y no puede ser pedido"),
    PEDIDO_NO_ENCONTRADO("El pedido no se encuentra registrado"),
    PEDIDO_NO_PENDIENTE("El pedido no se encuentra en estado pendiente"),
    PEDIDO_YA_FUE_ACTUALIZADO("El pedido ya fue actualizado por otro usuario, intente nuevamente"),
    PEDIDO_NO_EN_PREPARACION("El pedido no se encuentra en estado en preparación"),
    PEDIDO_NO_ASIGNADO_EMPLEADO("El pedido no está asignado al empleado"),
    PEDIDO_NO_ESTA_LISTO("El pedido no está en estado listo"),
    PIN_SEGURIDAD_INVALIDO("El pin de seguridad es inválido"),

    //NOTIFICACIONES
    PEDIDO_LISTO("El pedido está listo su pin de seguridad es: %s"),
    PEDIDO_NO_CANCELADO("Lo sentimos, tu pedido no se encuentra en estado pendiente y no puede ser cancelado"),
    ;

    private final String mensaje;
}