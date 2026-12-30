package co.com.plazoleta.usecase.metricas;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.metricas.TiempoPedidosEntregado;
import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ObtenerTiempoPedidosEntregadoUseCase {

    private final AutenticadorGateway autenticadorGateway;
    private final RestauranteRepository restauranteRepository;

    public Pagina<TiempoPedidosEntregado> execute(Paginacion paginacion) {
        UsuarioAutenticado usuarioAutenticado = autenticadorGateway.obtenerUsuarioAutenticado();

        Long restauranteId = restauranteRepository.obtenerRestauranteIdPorPropietario(usuarioAutenticado.getId())
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.PROPIETARION_SIN_RESTAURANTE));

        return restauranteRepository.obtenerTiempoPedidosEntregado(restauranteId, paginacion);
    }
}