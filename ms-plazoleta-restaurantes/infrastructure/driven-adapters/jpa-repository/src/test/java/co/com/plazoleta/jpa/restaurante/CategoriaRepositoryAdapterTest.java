package co.com.plazoleta.jpa.restaurante;

import co.com.plazoleta.jpa.categoria.CategoriaEntity;
import co.com.plazoleta.jpa.categoria.CategoriaJpaRepository;
import co.com.plazoleta.jpa.categoria.CategoriaRepositoryAdapter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoriaRepositoryAdapterTest {

    @Mock
    private CategoriaJpaRepository categoriaJpaRepository;

    @InjectMocks
    private CategoriaRepositoryAdapter categoriaRepositoryAdapter;

    private final Long categoriaId = 1L;

    @Test
    void obtenerCategoriaPorId_categoriaObtenidaConExito() {
        var categoriaEsperada = new CategoriaEntity();
        categoriaEsperada.setId(categoriaId);

        when(categoriaJpaRepository.findById(categoriaId)).thenReturn(Optional.of(categoriaEsperada));

        var categoria = categoriaRepositoryAdapter.obtenerCategoriaPorId(categoriaId);

        assertTrue(categoria.isPresent());
        assertEquals(categoriaEsperada.getId(), categoria.get().getId());
        verify(categoriaJpaRepository).findById(categoriaId);
    }

    @Test
    void obtenerCategoriaPorId_debeRetornarOptionalVacio_cuandoCategoriaNoExiste() {
        when(categoriaJpaRepository.findById(categoriaId)).thenReturn(Optional.empty());

        var categoria = categoriaRepositoryAdapter.obtenerCategoriaPorId(categoriaId);

        assertTrue(categoria.isEmpty());
        verify(categoriaJpaRepository).findById(categoriaId);
    }
}