package co.com.plazoleta.usecase.restaurante;

import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.restaurante.RestauranteListado;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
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
class ListarRestaurantesUseCaseTest {

    @Mock
    private RestauranteRepository restauranteRepository;

    @InjectMocks
    private ListarRestaurantesUseCase listarRestaurantesUseCase;

    private int pagina = 0;
    private int tamano = 10;

    @Test
    void listarRestaurantes_debeRetornarRestaurantesPaginados_cuandoExistenRegistros() {
        List<RestauranteListado> restaurantes = Collections.singletonList(new RestauranteListado());
        var resultadoEsperado = new Pagina<>(restaurantes, pagina, tamano, restaurantes.size(), restaurantes.size());
        when(restauranteRepository.obtenerRestauranteListadoPaginado(pagina, tamano))
                .thenReturn(resultadoEsperado);

        var resultado = listarRestaurantesUseCase.execute(pagina, tamano);

        assertSame(resultadoEsperado, resultado);
        assertEquals(1, resultado.contenido().size());
        verify(restauranteRepository).obtenerRestauranteListadoPaginado(pagina, tamano);
    }

    @Test
    void listarRestaurantes_debeRetornarPaginaVacia_cuandoNoExistenRegistros() {
        List<RestauranteListado> restaurantes = Collections.emptyList();
        var paginaVacia = new Pagina<>(restaurantes, pagina, tamano, 0, 0);

        when(restauranteRepository.obtenerRestauranteListadoPaginado(pagina, tamano)).thenReturn(paginaVacia);

        var resultado = listarRestaurantesUseCase.execute(pagina, tamano);

        assertSame(paginaVacia, resultado);
        assertTrue(resultado.contenido().isEmpty());
        verify(restauranteRepository).obtenerRestauranteListadoPaginado(pagina, tamano);
    }
}
