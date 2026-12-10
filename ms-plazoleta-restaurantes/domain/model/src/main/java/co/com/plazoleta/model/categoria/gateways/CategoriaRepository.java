package co.com.plazoleta.model.categoria.gateways;

import co.com.plazoleta.model.categoria.Categoria;
import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.NoEncontradoException;

import java.util.Optional;

public interface CategoriaRepository {

    Optional<Categoria> obtenerCategoriaPorId(Long categoriaId);

    default Categoria obtenerPorIdOError(Long categoriaId) {
        return obtenerCategoriaPorId(categoriaId)
                .orElseThrow(() -> new NoEncontradoException(MensajesEnum.CATEGORIA_NO_ENCONTRADA));
    }
}
