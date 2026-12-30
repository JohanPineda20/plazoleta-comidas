package co.com.plazoleta.api.dto.response;

import co.com.plazoleta.model.enums.MensajesEnum;
import lombok.Builder;

import java.util.List;

@Builder
public record HttpResponse<T>(
        T datos,
        String codigo,
        String descripcion,
        List<String> campos
) {

    public static <T> HttpResponse<T> exitoso(T datos) {
        return HttpResponse.<T>builder()
                .datos(datos)
                .build();
    }

    public static <T> HttpResponse<T> error(String codigo, String descripcion, List<String> campos) {
        return HttpResponse.<T>builder()
                .codigo(codigo)
                .descripcion(descripcion)
                .campos(campos)
                .build();
    }

    public static <T> HttpResponse<T> error(MensajesEnum mensajesEnum) {
        return HttpResponse.<T>builder()
                .codigo(mensajesEnum.name())
                .descripcion(mensajesEnum.getMensaje())
                .build();
    }

    public static <T> HttpResponse<T> error(MensajesEnum mensajesEnum, List<String> campos) {
        return HttpResponse.<T>builder()
                .codigo(mensajesEnum.name())
                .descripcion(mensajesEnum.getMensaje())
                .campos(campos)
                .build();
    }
}
