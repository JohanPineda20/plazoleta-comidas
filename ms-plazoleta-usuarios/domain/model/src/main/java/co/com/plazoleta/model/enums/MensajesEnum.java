package co.com.plazoleta.model.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum MensajesEnum {

    CAMPOS_INVALIDOS("Los campos ingresados son inválidos"),
    ERROR_SERVICIO_EXTERNO("Servicio no disponible temporalmente"),
    CREDENCIALES_INVALIDAS("Usuario o contraseña incorrectos"),
    AUTENTICACION_FALLIDA("El token es inválido"),
    ACCESO_DENEGADO("No tiene permisos para acceder a este recurso"),

    //USUARIOS
    MAYOR_EDAD("El usuario debe ser mayor de edad"),
    USUARIO_YA_EXISTE("El usuario ya se encuentra registrado"),
    USUARIO_NO_ENCONTRADO("El usuario no se encuentra registrado"),
    RESTAURANTE_ID_OBLIGATORIO("El id del restaurante es obligatorio para crear un empleado"),
    ;

    private final String mensaje;
}