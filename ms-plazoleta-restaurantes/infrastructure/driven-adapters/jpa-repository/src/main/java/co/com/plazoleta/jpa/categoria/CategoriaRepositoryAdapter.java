package co.com.plazoleta.jpa.categoria;

import co.com.plazoleta.model.categoria.Categoria;
import co.com.plazoleta.model.categoria.gateways.CategoriaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class CategoriaRepositoryAdapter implements CategoriaRepository {

    private final CategoriaJpaRepository categoriaJpaRepository;

    @Override
    public Optional<Categoria> obtenerCategoriaPorId(Long categoriaId) {
        return categoriaJpaRepository.findById(categoriaId)
                .map(CategoriaEntity::convertirADominio);
    }
}