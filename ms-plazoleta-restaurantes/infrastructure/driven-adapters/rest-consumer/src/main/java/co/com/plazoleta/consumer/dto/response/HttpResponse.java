package co.com.plazoleta.consumer.dto.response;

import lombok.Builder;

import java.util.List;

@Builder
public record HttpResponse<T>(
        T datos,
        String codigo,
        String descripcion,
        List<String> campos
) {
}
