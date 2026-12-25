package co.com.plazoleta.model.usuario.gateways;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.usuario.Usuario;

import java.util.Optional;

public interface UsuarioGateway {
    Optional<Usuario> obtenerUsuarioPorId(Long usuarioId);

    default Usuario obtenerUsuarioPorIdOError(Long usuarioId) {
        return obtenerUsuarioPorId(usuarioId)
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.USUARIO_NO_ENCONTRADO));
    }
}
