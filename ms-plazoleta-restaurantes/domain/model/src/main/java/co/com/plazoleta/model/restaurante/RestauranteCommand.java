package co.com.plazoleta.model.restaurante;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class RestauranteCommand {
    private final String nombre;
    private final String nit;
    private final String direccion;
    private final String telefono;
    private final String urlLogo;
    private final Long usuarioId;
}