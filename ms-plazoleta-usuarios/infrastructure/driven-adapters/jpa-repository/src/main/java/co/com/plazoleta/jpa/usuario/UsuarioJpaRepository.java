package co.com.plazoleta.jpa.usuario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface UsuarioJpaRepository extends JpaRepository<UsuarioEntity, Long> {

    @Query("""
        SELECT u
        FROM UsuarioEntity u
        JOIN FETCH u.rol
        WHERE (:id IS NOT NULL AND u.id = :id)
           OR (:correo IS NOT NULL AND u.correo = :correo)
    """)
    Optional<UsuarioEntity> obtenerUsuarioConRolPorIdOCorreo(@Param("id") Long id,
                                                             @Param("correo") String correo);
}