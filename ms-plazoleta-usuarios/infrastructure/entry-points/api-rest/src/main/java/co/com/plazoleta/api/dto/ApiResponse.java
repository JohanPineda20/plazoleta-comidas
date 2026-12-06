package co.com.plazoleta.api.dto;

import co.com.plazoleta.model.enums.MensajesEnum;
import lombok.Builder;

import java.util.List;

@Builder
public record ApiResponse<T>(
        T datos,
        String codigo,
        String descripcion,
        List<String> campos
) {

    public static <T> ApiResponse<T> exitoso(T datos) {
        return ApiResponse.<T>builder()
                .datos(datos)
                .build();
    }

    public static <T> ApiResponse<T> error(MensajesEnum mensajesEnum) {
        return ApiResponse.<T>builder()
                .codigo(mensajesEnum.name())
                .descripcion(mensajesEnum.getMensaje())
                .build();
    }
    public static <T> ApiResponse<T> error(MensajesEnum mensajesEnum, List<String> campos) {
        return ApiResponse.<T>builder()
                .codigo(mensajesEnum.name())
                .descripcion(mensajesEnum.getMensaje())
                .campos(campos)
                .build();
    }
}
