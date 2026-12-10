package co.com.plazoleta.jpa.restaurante;

import co.com.plazoleta.jpa.categoria.CategoriaEntity;
import co.com.plazoleta.jpa.categoria.CategoriaJpaRepository;
import co.com.plazoleta.jpa.plato.PlatoEntity;
import co.com.plazoleta.jpa.plato.PlatoJpaRepository;
import co.com.plazoleta.jpa.plato.PlatoRepositoryAdapter;
import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.plato.Plato;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PlatoRepositoryAdapterTest {

    @Mock
    private CategoriaJpaRepository categoriaJpaRepository;

    @Mock
    private RestauranteJpaRepository restauranteJpaRepository;

    @Mock
    private PlatoJpaRepository platoJpaRepository;

    @InjectMocks
    private PlatoRepositoryAdapter platoRepositoryAdapter;

    private final Long id = 1L;

    @Test
    void guardarPlato_platoGuardadoConExito() {
        var plato = new Plato();
        plato.setNombre("Prueba Plato");
        plato.setCategoriaId(id);
        plato.setRestauranteId(id);
        plato.setActivo(true);

        when(categoriaJpaRepository.getReferenceById(id))
                .thenReturn(new CategoriaEntity());
        when(restauranteJpaRepository.getReferenceById(id))
                .thenReturn(new RestauranteEntity());
        when(platoJpaRepository.saveAndFlush(any(PlatoEntity.class)))
                .thenAnswer(invocation -> {
                    PlatoEntity entity = invocation.getArgument(0);
                    entity.setId(id);
                    return entity;
                });

        var platoGuardado = platoRepositoryAdapter.guardarPlato(plato);

        assertEquals(id, platoGuardado.getId());
        assertEquals(plato.getNombre(), platoGuardado.getNombre());
        assertEquals(plato.getActivo(), platoGuardado.getActivo());
        assertNull(platoGuardado.getCategoriaId());
        assertNull(platoGuardado.getRestauranteId());
        verify(platoJpaRepository).saveAndFlush(any(PlatoEntity.class));
    }

    @Test
    void guardarPlato_debeArrojarConflictoException_cuandoPlatoYaExiste() {
        var plato = new Plato();
        plato.setCategoriaId(id);
        plato.setRestauranteId(id);

        when(categoriaJpaRepository.getReferenceById(id))
                .thenReturn(new CategoriaEntity());
        when(restauranteJpaRepository.getReferenceById(id))
                .thenReturn(new RestauranteEntity());
        when(platoJpaRepository.saveAndFlush(any(PlatoEntity.class)))
                .thenThrow(DataIntegrityViolationException.class);

        ConflictoException exception = assertThrows(
                ConflictoException.class,
                () -> platoRepositoryAdapter.guardarPlato(plato)
        );

        assertEquals(MensajesEnum.PLATO_YA_EXISTE, exception.getMensajesEnum());
        verify(platoJpaRepository).saveAndFlush(any(PlatoEntity.class));
    }
}