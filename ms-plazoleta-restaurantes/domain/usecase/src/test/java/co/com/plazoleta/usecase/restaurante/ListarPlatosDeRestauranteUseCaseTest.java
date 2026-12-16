package co.com.plazoleta.usecase.restaurante;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.plato.PlatoDetalle;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import co.com.plazoleta.model.restaurante.RestauranteListado;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.usecase.plato.ListarPlatosDeRestauranteUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Collections;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class ListarPlatosDeRestauranteUseCaseTest {

    @Mock
    private RestauranteRepository restauranteRepository;

    @Mock
    private PlatoRepository platoRepository;

    @InjectMocks
    private ListarPlatosDeRestauranteUseCase listarPlatosDeRestaurantesUseCase;

    private Long id = 1L;
    private final Paginacion paginacion = new Paginacion(0, 10);

    @Test
    void listarPlatosDeRestaurante_debeRetornarRestaurantesPaginados_cuandoExistenRegistros() {
        List<PlatoDetalle> platos = Collections.singletonList(new PlatoDetalle());
        var resultadoEsperado = new Pagina<>(platos, paginacion.pagina(), paginacion.tamano(), platos.size(), platos.size());
        when(restauranteRepository.existeRestaurantePorId(id)).thenReturn(true);
        when(platoRepository.obtenerPlatosDeRestaurantePaginado(id, paginacion, id)).thenReturn(resultadoEsperado);

        var resultado = listarPlatosDeRestaurantesUseCase.execute(id, paginacion, id);

        assertSame(resultadoEsperado, resultado);
        assertEquals(1, resultado.contenido().size());
        verify(platoRepository).obtenerPlatosDeRestaurantePaginado(id, paginacion, id);
    }

    @Test
    void listarPlatosDeRestaurante_debeRetornarPaginaVacia_cuandoNoExistenRegistros() {
        List<PlatoDetalle> platos = Collections.emptyList();
        var paginaVacia = new Pagina<>(platos, paginacion.pagina(), paginacion.tamano(), 0, 0);
        when(restauranteRepository.existeRestaurantePorId(id)).thenReturn(true);
        when(platoRepository.obtenerPlatosDeRestaurantePaginado(id, paginacion, id)).thenReturn(paginaVacia);

        var resultado = listarPlatosDeRestaurantesUseCase.execute(id, paginacion, id);

        assertSame(paginaVacia, resultado);
        assertTrue(resultado.contenido().isEmpty());
        verify(platoRepository).obtenerPlatosDeRestaurantePaginado(id, paginacion, id);
    }

    @Test
    void listarPlatosDeRestaurante_debeLanzarNoEncontrado_cuandoRestauranteNoExiste() {
        when(restauranteRepository.existeRestaurantePorId(id)).thenReturn(false);

        NoEncontradoException noEncontradoException = assertThrows(NoEncontradoException.class, () -> listarPlatosDeRestaurantesUseCase.execute(id, paginacion, id));

        assertEquals(MensajesEnum.RESTAURANTE_NO_ENCONTRADO, noEncontradoException.getMensajesEnum());
        verifyNoInteractions(platoRepository);
    }
}