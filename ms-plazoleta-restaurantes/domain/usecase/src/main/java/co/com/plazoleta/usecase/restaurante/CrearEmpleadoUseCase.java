package co.com.plazoleta.usecase.restaurante;

import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CrearEmpleadoUseCase {

    private final RestauranteRepository restauranteRepository;
    private final AutenticadorGateway autenticadorGateway;

    public void execute(Long restauranteId, Long empleadoId) {
        var restaurante = restauranteRepository.obtenerPorIdOError(restauranteId);

        UsuarioAutenticado usuarioAutenticado = autenticadorGateway.obtenerUsuarioAutenticado();
        restaurante.validarPropietario(usuarioAutenticado);

        restauranteRepository.crearEmpleadoEnRestaurante(restauranteId, empleadoId);
    }
}