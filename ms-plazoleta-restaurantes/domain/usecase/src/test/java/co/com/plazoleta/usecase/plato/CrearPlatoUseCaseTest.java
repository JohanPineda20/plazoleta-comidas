package co.com.plazoleta.usecase.plato;

import co.com.plazoleta.model.categoria.Categoria;
import co.com.plazoleta.model.categoria.gateways.CategoriaRepository;
import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.AutorizacionException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.plato.Plato;
import co.com.plazoleta.model.plato.PlatoDetalle;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.restaurante.gateways.RestauranteRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CrearPlatoUseCaseTest {

    @Mock
    private CategoriaRepository categoriaRepository;

    @Mock
    private RestauranteRepository restauranteRepository;

    @Mock
    private PlatoRepository platoRepository;

    @Mock
    private AutenticadorGateway autenticadorGateway;

    @InjectMocks
    private CrearPlatoUseCase crearPlatoUseCase;

    private final Long id = 1L;

    @Test
    void execute_shouldCreatePlatoSuccessfully() {
        Plato plato = crearPlato();
        Categoria categoria = crearCategoria();
        Restaurante restaurante = crearRestaurante();
        UsuarioAutenticado usuarioAutenticado = crearUsuarioAutenticado();
        when(restauranteRepository.obtenerPorIdOError(plato.getRestauranteId()))
                .thenReturn(restaurante);
        when(categoriaRepository.obtenerPorIdOError(plato.getCategoriaId()))
                .thenReturn(categoria);
        when(autenticadorGateway.obtenerUsuarioAutenticado())
                .thenReturn(usuarioAutenticado);
        when(platoRepository.guardarPlato(plato))
                .thenAnswer(invocation -> invocation.getArgument(0));

        PlatoDetalle resultado = crearPlatoUseCase.execute(plato);

        assertThat(resultado).isNotNull();
        assertEquals(plato.getCategoriaId(), resultado.getCategoria().getId());
        verify(restauranteRepository).obtenerPorIdOError(plato.getRestauranteId());
        verify(categoriaRepository).obtenerPorIdOError(plato.getCategoriaId());
        verify(autenticadorGateway).obtenerUsuarioAutenticado();
        verify(platoRepository).guardarPlato(plato);
    }

    @Test
    void execute_shouldPropagateExceptionWhenRestaurantDoesNotExist() {
        Plato plato = crearPlato();
        when(restauranteRepository.obtenerPorIdOError(plato.getRestauranteId()))
                .thenThrow(new NoEncontradoException(MensajesEnum.RESTAURANTE_NO_ENCONTRADO));

        assertThatThrownBy(() -> crearPlatoUseCase.execute(plato))
                .isInstanceOf(NoEncontradoException.class)
                .hasMessage(MensajesEnum.RESTAURANTE_NO_ENCONTRADO.getMensaje());

        verifyNoInteractions(categoriaRepository);
        verifyNoInteractions(autenticadorGateway);
        verifyNoInteractions(platoRepository);
    }

    @Test
    void execute_shouldPropagateExceptionWhenCategoryDoesNotExist() {
        Plato plato = crearPlato();
        Restaurante restaurante = crearRestaurante();

        when(restauranteRepository.obtenerPorIdOError(plato.getRestauranteId()))
                .thenReturn(restaurante);
        when(categoriaRepository.obtenerPorIdOError(plato.getCategoriaId()))
                .thenThrow(new NoEncontradoException(MensajesEnum.CATEGORIA_NO_ENCONTRADA));

        assertThatThrownBy(() -> crearPlatoUseCase.execute(plato))
                .isInstanceOf(NoEncontradoException.class)
                .hasMessage(MensajesEnum.CATEGORIA_NO_ENCONTRADA.getMensaje());

        verifyNoInteractions(autenticadorGateway);
        verifyNoInteractions(platoRepository);
    }

    @Test
    void execute_shouldNotSavePlatoWhenUserIsNotRestaurantOwner() {
        Plato plato = crearPlato();
        Restaurante restaurante = crearRestaurante();
        Categoria categoria = crearCategoria();
        UsuarioAutenticado usuarioAutenticado = new UsuarioAutenticado(2L, null, null, null);
        when(restauranteRepository.obtenerPorIdOError(plato.getRestauranteId()))
                .thenReturn(restaurante);
        when(categoriaRepository.obtenerPorIdOError(plato.getCategoriaId()))
                .thenReturn(categoria);
        when(autenticadorGateway.obtenerUsuarioAutenticado())
                .thenReturn(usuarioAutenticado);

        assertThatThrownBy(() -> crearPlatoUseCase.execute(plato))
                .isInstanceOf(AutorizacionException.class)
                .hasMessage(MensajesEnum.ACCESO_DENEGADO.getMensaje());

        verifyNoInteractions(platoRepository);
    }

    private Restaurante crearRestaurante() {
        return Restaurante.builder()
                .id(1L)
                .nombre("Restaurante de Prueba")
                .propietarioId(1L)
                .build();
    }

    private UsuarioAutenticado crearUsuarioAutenticado() {
        return new UsuarioAutenticado(id, null, null, null);
    }

    private Categoria crearCategoria() {
        return new Categoria(id, null, null);
    }

    private Plato crearPlato() {
        return new Plato(null,null, null, null, id, id);
    }
}