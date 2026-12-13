package co.com.plazoleta.usecase.usuario;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ObtenerUsuarioPorIdUseCase {

    private final UsuarioRepository usuarioRepository;

    public Usuario execute(Long id) {
        return usuarioRepository.obtenerUsuarioConRolPorId(id)
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.USUARIO_NO_ENCONTRADO));
    }
}