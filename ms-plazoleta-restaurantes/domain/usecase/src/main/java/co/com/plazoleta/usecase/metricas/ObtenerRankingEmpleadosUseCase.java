package co.com.plazoleta.usecase.metricas;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.metricas.RankingEmpleados;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class ObtenerRankingEmpleadosUseCase {

    private final AutenticadorGateway autenticadorGateway;
    private final RestauranteRepository restauranteRepository;

    public List<RankingEmpleados> execute() {
        UsuarioAutenticado usuarioAutenticado = autenticadorGateway.obtenerUsuarioAutenticado();

        Long restauranteId = restauranteRepository.obtenerRestauranteIdPorPropietario(usuarioAutenticado.getId())
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.PROPIETARION_SIN_RESTAURANTE));

        return restauranteRepository.obtenerRankingEmpleados(restauranteId);
    }
}