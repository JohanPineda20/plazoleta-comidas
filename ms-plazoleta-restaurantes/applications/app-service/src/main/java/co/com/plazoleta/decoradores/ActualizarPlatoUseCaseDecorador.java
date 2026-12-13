package co.com.plazoleta.decoradores;

import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import co.com.plazoleta.usecase.plato.ActualizarPlatoUseCase;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Primary
@Component
public class ActualizarPlatoUseCaseDecorador extends ActualizarPlatoUseCase {


    public ActualizarPlatoUseCaseDecorador(PlatoRepository platoRepository, AutenticadorGateway autenticadorGateway) {
        super(platoRepository, autenticadorGateway);
    }

    @Transactional
    @Override
    public void execute(Long platoId, String descripcion, BigDecimal precio) {
        super.execute(platoId, descripcion, precio);
    }
}