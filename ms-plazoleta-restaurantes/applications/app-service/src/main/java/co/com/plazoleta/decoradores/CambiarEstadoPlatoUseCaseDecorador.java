package co.com.plazoleta.decoradores;

import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import co.com.plazoleta.usecase.plato.CambiarEstadoPlatoUseCase;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Primary
@Component
public class CambiarEstadoPlatoUseCaseDecorador extends CambiarEstadoPlatoUseCase {


    public CambiarEstadoPlatoUseCaseDecorador(PlatoRepository platoRepository, AutenticadorGateway autenticadorGateway) {
        super(platoRepository, autenticadorGateway);
    }

    @Transactional
    @Override
    public void execute(Long platoId) {
        super.execute(platoId);
    }
}