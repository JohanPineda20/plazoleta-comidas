package co.com.plazoleta.usecase.plato;

import co.com.plazoleta.model.categoria.gateways.CategoriaRepository;
import co.com.plazoleta.model.plato.Plato;
import co.com.plazoleta.model.plato.PlatoDetalle;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CrearPlatoUseCase {

    private final CategoriaRepository categoriaRepository;
    private final RestauranteRepository restauranteRepository;
    private final PlatoRepository platoRepository;

    public PlatoDetalle execute(Plato plato) {
        var restaurante = restauranteRepository.obtenerPorIdOError(plato.getRestauranteId());
        var categoria = categoriaRepository.obtenerPorIdOError(plato.getCategoriaId());

        //TODO: Validar que el restaurante pertenezca al propietario que está creando el plato (obtener info del token)

        var platoCreado = platoRepository.guardarPlato(plato);
        return new PlatoDetalle(platoCreado, categoria, restaurante);
    }
}