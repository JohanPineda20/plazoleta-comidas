package co.com.plazoleta.decoradores;

import co.com.plazoleta.model.eventos.gateway.PublicadorEventosGateway;
import co.com.plazoleta.model.pedido.gateways.GeneradorPinGateway;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import co.com.plazoleta.usecase.pedido.AsignarPedidoUseCase;
import co.com.plazoleta.usecase.pedido.PedidoListoUseCase;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Primary
@Component
public class PedidoListoUseCaseDecorador extends PedidoListoUseCase {

    public PedidoListoUseCaseDecorador(PedidoRepository pedidoRepository,
                                       AutenticadorGateway autenticadorGateway,
                                       GeneradorPinGateway generadorPinGateway,
                                       PublicadorEventosGateway publicadorEventosGateway) {
        super(pedidoRepository, autenticadorGateway, generadorPinGateway, publicadorEventosGateway);
    }

    @Transactional
    @Override
    public void execute(Long pedidoId) {
        super.execute(pedidoId);
    }
}