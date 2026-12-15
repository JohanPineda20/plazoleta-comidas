package co.com.plazoleta.jpa.restaurante;

import co.com.plazoleta.model.restaurante.RestauranteListado;

public interface RestauranteListadoProjection {
    Long getId();
    String getNombre();
    String getUrlLogo();

    default RestauranteListado convertirADominio() {
        return new RestauranteListado(
                getId(),
                getNombre(),
                getUrlLogo()
        );
    }
}
