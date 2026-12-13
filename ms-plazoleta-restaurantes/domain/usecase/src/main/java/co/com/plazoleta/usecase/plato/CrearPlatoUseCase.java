package co.com.plazoleta.usecase.plato;

import co.com.plazoleta.model.categoria.gateways.CategoriaRepository;
import co.com.plazoleta.model.plato.Plato;
import co.com.plazoleta.model.plato.PlatoDetalle;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CrearPlatoUseCase {

    private final CategoriaRepository categoriaRepository;
    private final RestauranteRepository restauranteRepository;
    private final PlatoRepository platoRepository;
    private final AutenticadorGateway autenticadorGateway;

    public PlatoDetalle execute(Plato plato) {
        var restaurante = restauranteRepository.obtenerPorIdOError(plato.getRestauranteId());
        var categoria = categoriaRepository.obtenerPorIdOError(plato.getCategoriaId());

        UsuarioAutenticado usuarioAutenticado = autenticadorGateway.obtenerUsuarioAutenticado();
        restaurante.validarPropietario(usuarioAutenticado);

        var platoCreado = platoRepository.guardarPlato(plato);
        return new PlatoDetalle(platoCreado, categoria, restaurante, usuarioAutenticado);
    }
}