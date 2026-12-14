package co.com.plazoleta.jpa.usuario;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.gateways.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UsuarioRepositoryAdapter implements UsuarioRepository {

    private final UsuarioJpaRepository usuarioJpaRepository;

    @Override
    public Usuario guardarUsuario(Usuario usuario, String claveCodificada) {
        try {
            UsuarioEntity usuarioEntity = usuarioJpaRepository.saveAndFlush(new UsuarioEntity(usuario, claveCodificada));
            return usuarioEntity.convertirADominio();
        } catch (DataIntegrityViolationException _) {
            throw new ConflictoException(MensajesEnum.USUARIO_YA_EXISTE);
        }
    }

    @Override
    public Optional<Usuario> obtenerUsuarioConRolPorId(Long id) {
        return usuarioJpaRepository.obtenerUsuarioConRolPorIdOCorreo(id, null)
                .map(UsuarioEntity::convertirADominio);
    }

    @Override
    public Optional<Usuario> obtenerUsuarioConRolPorCorreo(String correo) {
        return usuarioJpaRepository.obtenerUsuarioConRolPorIdOCorreo(null, correo)
                .map(UsuarioEntity::convertirADominio);
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    @Override
    public void eliminarUsuarioPorId(Long id) {
        usuarioJpaRepository.deleteById(id);
    }
}