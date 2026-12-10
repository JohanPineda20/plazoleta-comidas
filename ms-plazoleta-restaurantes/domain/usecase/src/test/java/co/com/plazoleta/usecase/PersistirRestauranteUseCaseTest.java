package co.com.plazoleta.usecase;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.usecase.restaurante.PersistirRestauranteUseCase;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class PersistirRestauranteUseCaseTest {

    @Mock
    private RestauranteRepository restauranteRepository;

    @InjectMocks
    private PersistirRestauranteUseCase persistirRestauranteUseCase;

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
    void persistirRestaurante_persistidoConExito() {
        when(restauranteRepository.existeRestaurantePorPropietarioId(propietarioId))
                .thenReturn(false);
        when(restauranteRepository.guardarRestaurante(restaurante))
                .thenAnswer(invocation -> invocation.getArgument(0));

        Restaurante restaurantePersistido = persistirRestauranteUseCase.execute(restaurante);

        assertNotNull(restaurantePersistido);
        assertEquals(restaurante.getNombre(), restaurantePersistido.getNombre());
        verify(restauranteRepository).guardarRestaurante(restaurante);
    }

    @Test
    void persistirRestaurante_debeArrojarConflictoException_cuandoRestauranteYaExistePorPropietario() {
        when(restauranteRepository.existeRestaurantePorPropietarioId(propietarioId))
                .thenReturn(true);

        ConflictoException e = assertThrows(ConflictoException.class, () -> {
            persistirRestauranteUseCase.execute(restaurante);
        });

        assertEquals(MensajesEnum.PROPIETARIO_YA_TIENE_RESTAURANTE.getMensaje(), e.getMessage());
        verify(restauranteRepository, never()).guardarRestaurante(restaurante);
    }
}