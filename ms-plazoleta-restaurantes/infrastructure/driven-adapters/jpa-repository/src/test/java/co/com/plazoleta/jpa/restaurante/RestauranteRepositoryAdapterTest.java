package co.com.plazoleta.jpa.restaurante;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.restaurante.Restaurante;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DataIntegrityViolationException;

import java.util.Optional;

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
        restaurante = Restaurante.builder()
                .nombre("Restaurante Prueba")
                .nit("900123456")
                .direccion("Calle 10 # 20-30")
                .telefono("3001234567")
                .urlLogo("https://logo.com/restaurante.png")
                .propietarioId(propietarioId)
                .build();
    }

    @Test
    void guardarRestaurante_guardaCorrectamente() {
        when(restauranteJpaRepository.saveAndFlush(any(RestauranteEntity.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Restaurante resultado = restauranteRepositoryAdapter.guardarRestaurante(restaurante);

        assertNotNull(resultado);
        verify(restauranteJpaRepository).saveAndFlush(any(RestauranteEntity.class));
    }

    @Test
    void guardarRestaurante_lanzaConflicto_cuandoRestauranteYaExiste() {
        when(restauranteJpaRepository.saveAndFlush(any(RestauranteEntity.class)))
                .thenThrow(DataIntegrityViolationException.class);

        ConflictoException exception = assertThrows(
                ConflictoException.class,
                () -> restauranteRepositoryAdapter.guardarRestaurante(restaurante)
        );

        assertEquals(MensajesEnum.RESTAURANTE_YA_EXISTE, exception.getMensajesEnum());
        verify(restauranteJpaRepository).saveAndFlush(any(RestauranteEntity.class));
    }

    @Test
    void obtenerRestaurantePorId_retornaRestaurante_cuandoExiste() {
        Long restauranteId = 1L;
        when(restauranteJpaRepository.findById(restauranteId))
                .thenReturn(Optional.of(new RestauranteEntity(restaurante)));

        var resultado = restauranteRepositoryAdapter.obtenerRestaurantePorId(restauranteId);

        assertTrue(resultado.isPresent());
        assertEquals(restaurante.getNombre(), resultado.get().getNombre());
        verify(restauranteJpaRepository).findById(restauranteId);
    }

    @Test
    void obtenerRestaurantePorId_retornaEmpty_cuandoNoExiste() {
        Long restauranteId = 1L;
        when(restauranteJpaRepository.findById(restauranteId))
                .thenReturn(Optional.empty());

        var resultado = restauranteRepositoryAdapter.obtenerRestaurantePorId(restauranteId);

        assertTrue(resultado.isEmpty());
        verify(restauranteJpaRepository).findById(restauranteId);
    }

    @Test
    void existeRestaurantePorPropietarioId_retornaTrue_cuandoExiste() {
        when(restauranteJpaRepository.existsByPropietarioId(propietarioId))
                .thenReturn(true);

        boolean existe = restauranteRepositoryAdapter.existeRestaurantePorPropietarioId(propietarioId);

        assertTrue(existe);
        verify(restauranteJpaRepository).existsByPropietarioId(propietarioId);
    }
}