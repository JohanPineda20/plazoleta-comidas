package co.com.plazoleta.decoradores;

import co.com.plazoleta.model.eventos.gateway.PublicadorEventosGateway;
import co.com.plazoleta.model.pedido.gateways.GeneradorPinGateway;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import co.com.plazoleta.usecase.pedido.EntregarPedidoUseCase;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Primary
@Component
public class EntregarPedidoUseCaseDecorador extends EntregarPedidoUseCase {

    public EntregarPedidoUseCaseDecorador(PedidoRepository pedidoRepository,
                                          AutenticadorGateway autenticadorGateway,
                                          RestauranteRepository restauranteRepository,
                                          GeneradorPinGateway generadorPinGateway,
                                          PublicadorEventosGateway publicadorEventosGateway) {
        super(pedidoRepository, autenticadorGateway, restauranteRepository, generadorPinGateway, publicadorEventosGateway);
    }

    @Transactional
    @Override
    public void execute(Long pedidoId, String pin) {
        super.execute(pedidoId, pin);
    }
}