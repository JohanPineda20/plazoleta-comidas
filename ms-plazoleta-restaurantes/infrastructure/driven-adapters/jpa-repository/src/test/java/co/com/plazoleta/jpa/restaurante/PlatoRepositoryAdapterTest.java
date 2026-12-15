package co.com.plazoleta.jpa.restaurante;

import co.com.plazoleta.jpa.categoria.CategoriaEntity;
import co.com.plazoleta.jpa.categoria.CategoriaJpaRepository;
import co.com.plazoleta.jpa.plato.PlatoConPropietarioProjection;
import co.com.plazoleta.jpa.plato.PlatoEntity;
import co.com.plazoleta.jpa.plato.PlatoJpaRepository;
import co.com.plazoleta.jpa.plato.PlatoRepositoryAdapter;
import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.plato.Plato;
import co.com.plazoleta.model.plato.PlatoConPropietario;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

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
        var plato = crearPlato();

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
        var plato = crearPlato();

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

    @Test
    void obtenerPlatoConPropietarioPorId_retornaPlato_cuandoExiste() {
        PlatoConPropietarioProjection projection = mock(PlatoConPropietarioProjection.class);
        PlatoConPropietario plato = new PlatoConPropietario();

        when(platoJpaRepository.obtenerPlatoConPropietarioById(id))
                .thenReturn(Optional.of(projection));

        when(projection.convertirADominio()).thenReturn(plato);

        Optional<PlatoConPropietario> resultado = platoRepositoryAdapter.obtenerPlatoConPropietarioPorId(id);

        assertTrue(resultado.isPresent());
        assertSame(plato, resultado.get());

        verify(platoJpaRepository).obtenerPlatoConPropietarioById(id);
        verify(projection).convertirADominio();
    }

    @Test
    void obtenerPlatoConPropietarioPorId_retornaOptionalVacio_cuandoNoExiste() {
        when(platoJpaRepository.obtenerPlatoConPropietarioById(id))
                .thenReturn(Optional.empty());

        Optional<PlatoConPropietario> resultado =
                platoRepositoryAdapter.obtenerPlatoConPropietarioPorId(id);

        assertTrue(resultado.isEmpty());
        verify(platoJpaRepository).obtenerPlatoConPropietarioById(id);
    }

    @Test
    void actualizarPlato_actualizaCorrectamente_cuandoExiste() {
        PlatoConPropietario plato = crearPlatoConPropietario();
        PlatoEntity platoEntity = crearPlatoEntity();

        when(platoJpaRepository.findById(id))
                .thenReturn(Optional.of(platoEntity));
        when(platoJpaRepository.saveAndFlush(platoEntity))
                .thenReturn(platoEntity);

        assertDoesNotThrow(() -> platoRepositoryAdapter.actualizarPlato(plato));

        assertEquals("Descripción del plato", platoEntity.getDescripcion());
        assertEquals(new BigDecimal("15000.00"), platoEntity.getPrecio());

        verify(platoJpaRepository).findById(id);
        verify(platoJpaRepository).saveAndFlush(platoEntity);
    }

    @Test
    void actualizarPlato_lanzaNoEncontradoException_cuandoNoExiste() {
        PlatoConPropietario plato = crearPlatoConPropietario();

        when(platoJpaRepository.findById(id))
                .thenReturn(Optional.empty());

        assertThrows(
                NoEncontradoException.class,
                () -> platoRepositoryAdapter.actualizarPlato(plato)
        );

        verify(platoJpaRepository).findById(id);
        verify(platoJpaRepository, never()).saveAndFlush(any());
    }

    @Test
    void actualizarPlato_lanzaConflictoException_cuandoExisteConflictoOptimista() {
        PlatoConPropietario plato = crearPlatoConPropietario();
        PlatoEntity platoEntity = crearPlatoEntity();

        when(platoJpaRepository.findById(id)).thenReturn(Optional.of(platoEntity));
        when(platoJpaRepository.saveAndFlush(platoEntity)).thenThrow(ObjectOptimisticLockingFailureException.class);

        ConflictoException conflictoException = assertThrows(
                ConflictoException.class,
                () -> platoRepositoryAdapter.actualizarPlato(plato)
        );

        assertEquals(MensajesEnum.PLATO_YA_FUE_ACTUALIZADO, conflictoException.getMensajesEnum());
        verify(platoJpaRepository).findById(id);
        verify(platoJpaRepository).saveAndFlush(platoEntity);
    }

    @Test
    void actualizarPlato_lanzaConflictoException_cuandoPlatoYaExiste() {
        PlatoConPropietario plato = crearPlatoConPropietario();
        PlatoEntity platoEntity = crearPlatoEntity();

        when(platoJpaRepository.findById(id)).thenReturn(Optional.of(platoEntity));
        when(platoJpaRepository.saveAndFlush(platoEntity)).thenThrow(DataIntegrityViolationException.class);

        ConflictoException conflictoException = assertThrows(
                ConflictoException.class,
                () -> platoRepositoryAdapter.actualizarPlato(plato)
        );

        assertEquals(MensajesEnum.PLATO_YA_EXISTE, conflictoException.getMensajesEnum());
        verify(platoJpaRepository).findById(id);
        verify(platoJpaRepository).saveAndFlush(platoEntity);
    }

    private Plato crearPlato() {
        Plato plato = new Plato();
        plato.setId(id);
        plato.setNombre("Prueba Plato");
        plato.setCategoriaId(id);
        plato.setRestauranteId(id);
        plato.setActivo(true);
        return plato;
    }

    private PlatoConPropietario crearPlatoConPropietario() {
        PlatoConPropietario plato = new PlatoConPropietario();
        plato.setId(id);
        plato.setDescripcion("Descripción del plato");
        plato.setPrecio(new BigDecimal("15000.00"));
        plato.setPropietarioId(1L);
        plato.setActivo(true);
        return plato;
    }

    private PlatoEntity crearPlatoEntity() {
        PlatoEntity platoEntity = new PlatoEntity();
        platoEntity.setId(id);
        return platoEntity;
    }
}