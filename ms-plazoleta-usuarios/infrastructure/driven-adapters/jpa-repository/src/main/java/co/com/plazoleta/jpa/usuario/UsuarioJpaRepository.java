package co.com.plazoleta.jpa.usuario;

import org.springframework.data.repository.CrudRepository;

public interface UsuarioJpaRepository extends CrudRepository<UsuarioEntity, Long> {
}