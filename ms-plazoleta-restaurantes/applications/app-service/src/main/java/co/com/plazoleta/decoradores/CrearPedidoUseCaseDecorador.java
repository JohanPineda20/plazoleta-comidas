package co.com.plazoleta.decoradores;

import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoPlato;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import co.com.plazoleta.model.plato.Plato;
import co.com.plazoleta.model.plato.PlatoDetalle;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import co.com.plazoleta.usecase.pedido.CrearPedidoUseCase;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Primary
@Component
public class CrearPedidoUseCaseDecorador extends CrearPedidoUseCase {

    public CrearPedidoUseCaseDecorador(PedidoRepository pedidoRepository,
                                       PlatoRepository platoRepository,
                                       RestauranteRepository restauranteRepository,
                                       AutenticadorGateway autenticadorGateway) {
        super(pedidoRepository, platoRepository, restauranteRepository, autenticadorGateway);
    }

    @Transactional
    @Override
    public Pedido execute(Long restauranteId, List<PedidoPlato> pedidoPlatos) {
        return super.execute(restauranteId, pedidoPlatos);
    }
}