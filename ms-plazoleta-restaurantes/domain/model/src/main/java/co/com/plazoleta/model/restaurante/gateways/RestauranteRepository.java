package co.com.plazoleta.model.restaurante.gateways;

import co.com.plazoleta.model.restaurante.Restaurante;

public interface RestauranteRepository {
    Restaurante guardarRestaurante(Restaurante restaurante);
}