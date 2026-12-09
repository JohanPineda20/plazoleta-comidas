package co.com.plazoleta.jpa.usuario;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.rol.Rol;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UsuarioRepositoryAdapter implements UsuarioRepository {

    private final UsuarioJpaRepository usuarioJpaRepository;

    @Override
    public Usuario guardarUsuario(Usuario usuario, String claveCodificada) {

        UsuarioEntity usuarioEntity;
        try {
            usuarioEntity = usuarioJpaRepository.save(new UsuarioEntity(usuario, claveCodificada));
        } catch (DataIntegrityViolationException _) {
            throw new ConflictoException(MensajesEnum.USUARIO_YA_EXISTE);
        }

        return usuarioEntity.convertirADominio();
    }

    @Override
    public Optional<Usuario> obtenerUsuarioPorId(Long id) {
        return usuarioJpaRepository.findById(id)
                .map(UsuarioEntity::convertirADominio);
    }
}