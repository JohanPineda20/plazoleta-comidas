package co.com.plazoleta.decoradores;

import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.UsuarioCommand;
import co.com.plazoleta.model.usuario.gateways.CodificadorClaveGateway;
import co.com.plazoleta.model.usuario.gateways.UsuarioRepository;
import co.com.plazoleta.usecase.usuario.CrearUsuarioUseCase;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Primary
@Component
public class CrearUsuarioUseCaseDecorador extends CrearUsuarioUseCase {

    public CrearUsuarioUseCaseDecorador(UsuarioRepository usuarioRepository, CodificadorClaveGateway codificadorClaveGateway) {
        super(usuarioRepository, codificadorClaveGateway);
    }

    @Transactional
    @Override
    public Usuario execute(UsuarioCommand usuarioCommand) {
        return super.execute(usuarioCommand);
    }
}