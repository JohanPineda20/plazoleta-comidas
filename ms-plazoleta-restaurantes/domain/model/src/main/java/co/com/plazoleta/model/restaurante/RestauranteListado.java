package co.com.plazoleta.model.restaurante;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Getter
@NoArgsConstructor
@AllArgsConstructor
public class RestauranteListado {
    private Long id;
    private String nombre;
    private String urlLogo;
}