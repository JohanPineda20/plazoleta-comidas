package co.com.plazoleta.decoradores;

import co.com.plazoleta.model.eventos.gateway.PublicadorEventosGateway;
import co.com.plazoleta.model.pedido.gateways.PedidoRepository;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import co.com.plazoleta.usecase.pedido.CancelarPedidoUseCase;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Primary
@Component
public class CancelarPedidoUseCaseDecorador extends CancelarPedidoUseCase {

    public CancelarPedidoUseCaseDecorador(PedidoRepository pedidoRepository,
                                          AutenticadorGateway autenticadorGateway,
                                          PublicadorEventosGateway publicadorEventosGateway) {
        super(pedidoRepository, autenticadorGateway, publicadorEventosGateway);
    }

    @Transactional
    @Override
    public void execute(Long pedidoId) {
        super.execute(pedidoId);
    }
}