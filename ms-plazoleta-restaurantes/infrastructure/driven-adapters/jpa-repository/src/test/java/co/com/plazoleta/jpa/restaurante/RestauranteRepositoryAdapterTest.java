package co.com.plazoleta.jpa.restaurante;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.usuario.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RestauranteRepositoryAdapterTest {

    @Mock
    private RestauranteJpaRepository restauranteJpaRepository;

    @InjectMocks
    private RestauranteRepositoryAdapter restauranteRepositoryAdapter;

    private Restaurante restaurante;
    private final Long propietarioId = 1L;

    @BeforeEach
    void setUp() {
        Usuario propietario = Usuario.builder()
                .id(propietarioId)
                .nombre("Juan")
                .apellido("Pérez")
                .build();
        restaurante = Restaurante.builder()
                .nombre("Restaurante Prueba")
                .nit("900123456")
                .direccion("Calle 10 # 20-30")
                .telefono("3001234567")
                .urlLogo("https://logo.com/restaurante.png")
                .propietario(propietario)
                .build();
    }

    @Test
    void guardarRestaurante_guardaCorrectamente() {
        when(restauranteJpaRepository.save(any(RestauranteEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Restaurante resultado = restauranteRepositoryAdapter.guardarRestaurante(restaurante);

        assertNotNull(resultado);
        verify(restauranteJpaRepository).save(any(RestauranteEntity.class));
        verify(restauranteJpaRepository, never()).existsByPropietarioId(anyLong());
    }

    @Test
    void guardarRestaurante_lanzaConflicto_cuandoPropietarioYaTieneRestaurante() {
        when(restauranteJpaRepository.save(any(RestauranteEntity.class)))
                .thenThrow(DataIntegrityViolationException.class);
        when(restauranteJpaRepository.existsByPropietarioId(propietarioId))
                .thenReturn(true);

        ConflictoException exception = assertThrows(
                ConflictoException.class,
                () -> restauranteRepositoryAdapter.guardarRestaurante(restaurante)
        );

        assertEquals(MensajesEnum.PROPIETARIO_YA_TIENE_RESTAURANTE, exception.getMensajesEnum());
        verify(restauranteJpaRepository).save(any(RestauranteEntity.class));
        verify(restauranteJpaRepository).existsByPropietarioId(propietarioId);
    }

    @Test
    void guardarRestaurante_lanzaConflicto_cuandoRestauranteYaExiste() {
        when(restauranteJpaRepository.save(any(RestauranteEntity.class)))
                .thenThrow(DataIntegrityViolationException.class);
        when(restauranteJpaRepository.existsByPropietarioId(propietarioId))
                .thenReturn(false);

        ConflictoException exception = assertThrows(
                ConflictoException.class,
                () -> restauranteRepositoryAdapter.guardarRestaurante(restaurante)
        );

        assertEquals(MensajesEnum.RESTAURANTE_YA_EXISTE, exception.getMensajesEnum());
        verify(restauranteJpaRepository).save(any(RestauranteEntity.class));
        verify(restauranteJpaRepository).existsByPropietarioId(propietarioId);
    }
}