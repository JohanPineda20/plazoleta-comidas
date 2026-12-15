package co.com.plazoleta.usecase.plato;


import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.plato.PlatoConPropietario;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ActualizarPlatoUseCaseTest {

    @Mock
    private PlatoRepository platoRepository;

    @Mock
    private AutenticadorGateway autenticadorGateway;

    @InjectMocks
    private ActualizarPlatoUseCase actualizarPlatoUseCase;

    private Long id = 1L;
    private String descripcion = "Descripción actual";
    private BigDecimal precio = new BigDecimal("20000");
    private PlatoConPropietario plato;

    @BeforeEach
    void setUp() {
        plato = new PlatoConPropietario();
        plato.setId(id);
        plato.setDescripcion("Descripción anterior");
        plato.setPrecio(new BigDecimal("20000"));
        plato.setPropietarioId(id);
    }

    @Test
    void actualizarPlato_platoActualizadoCorrectamente() {
        var usuarioAutenticado = crearUsuarioAutenticado();
        when(platoRepository.obtenerPlatoConPropietarioPorId(id))
                .thenReturn(Optional.of(plato));
        when(autenticadorGateway.obtenerUsuarioAutenticado()).thenReturn(usuarioAutenticado);

        actualizarPlatoUseCase.execute(id, descripcion, precio);

        assertEquals(descripcion, plato.getDescripcion());
        assertEquals(precio, plato.getPrecio());
        verify(platoRepository).obtenerPlatoConPropietarioPorId(id);
        verify(platoRepository).actualizarPlato(plato);
    }

    @Test
    void actualizarPlato_lanzaNoEncontradoException_CuandoPlatoNoExiste() {
        when(platoRepository.obtenerPlatoConPropietarioPorId(id))
                .thenReturn(Optional.empty());

        assertThrows(
                NoEncontradoException.class,
                () -> actualizarPlatoUseCase.execute(id, descripcion, precio)
        );

        verify(platoRepository, never()).actualizarPlato(any());
    }

    @Test
    void actualizarPlato_sinCambios_noActualizaRepositorio() {
        plato.setDescripcion(descripcion);
        plato.setPrecio(precio);
        var usuarioAutenticado = crearUsuarioAutenticado();

        when(platoRepository.obtenerPlatoConPropietarioPorId(id))
                .thenReturn(Optional.of(plato));
        when(autenticadorGateway.obtenerUsuarioAutenticado()).thenReturn(usuarioAutenticado);

        actualizarPlatoUseCase.execute(id, descripcion, precio);

        verify(platoRepository, never()).actualizarPlato(any());
    }

    private UsuarioAutenticado crearUsuarioAutenticado() {
        return new UsuarioAutenticado(id, null, null, null);
    }
}