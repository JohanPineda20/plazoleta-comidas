package co.com.plazoleta.usecase.usuario;

import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.UsuarioCommand;
import co.com.plazoleta.model.usuario.gateways.CodificadorClaveGateway;
import co.com.plazoleta.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CrearUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;
    private final CodificadorClaveGateway codificadorClaveGateway;

    public Usuario execute(UsuarioCommand usuarioCommand) {
        var usuario = new Usuario(usuarioCommand);
        return usuarioRepository.guardarUsuario(usuario, codificadorClaveGateway.codificar(usuarioCommand.getClave()));
    }
}