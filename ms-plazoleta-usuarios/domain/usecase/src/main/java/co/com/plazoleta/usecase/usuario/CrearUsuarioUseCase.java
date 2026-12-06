package co.com.plazoleta.usecase.usuario;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.UsuarioCommand;
import co.com.plazoleta.model.usuario.gateways.CodificadorClavePort;
import co.com.plazoleta.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CrearUsuarioUseCase {

    private final UsuarioRepository usuarioRepository;
    private final CodificadorClavePort codificadorClavePort;

    public Usuario execute(UsuarioCommand usuarioCommand) {

        var usuario = Usuario.crearUsuarioDesdeComando(usuarioCommand);

        if (!usuario.esMayorDeEdad()) {
            throw new ConflictoException(MensajesEnum.MAYOR_EDAD);
        }

        return usuarioRepository.guardarUsuario(
                usuario,
                codificadorClavePort.codificar(usuarioCommand.getClave())
        );
    }
}