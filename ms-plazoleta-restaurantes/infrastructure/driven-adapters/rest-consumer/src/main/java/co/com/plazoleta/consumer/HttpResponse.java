package co.com.plazoleta.consumer;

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
}
