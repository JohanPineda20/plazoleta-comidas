package co.com.plazoleta.usecase.plato;


import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.plato.Plato;
import co.com.plazoleta.model.plato.PlatoConPropietario;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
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

    @InjectMocks
    private ActualizarPlatoUseCase actualizarPlatoUseCase;

    private Long platoId = 1L;
    private String descripcion = "Descripción actual";
    private BigDecimal precio = new BigDecimal("20000");
    private PlatoConPropietario plato;

    @BeforeEach
    void setUp() {
        plato = new PlatoConPropietario();
        plato.setId(platoId);
        plato.setDescripcion("Descripción anterior");
        plato.setPrecio(new BigDecimal("20000"));
    }

    @Test
    void actualizarPlato_platoActualizadoCorrectamente() {
        when(platoRepository.obtenerPlatoConPropietarioPorId(platoId))
                .thenReturn(Optional.of(plato));

        actualizarPlatoUseCase.execute(platoId, descripcion, precio);

        assertEquals(descripcion, plato.getDescripcion());
        assertEquals(precio, plato.getPrecio());
        verify(platoRepository).obtenerPlatoConPropietarioPorId(platoId);
        verify(platoRepository).actualizarPlato(plato);
    }

    @Test
    void actualizarPlato_lanzaNoEncontradoException_CuandoPlatoNoExiste() {
        when(platoRepository.obtenerPlatoConPropietarioPorId(platoId))
                .thenReturn(Optional.empty());

        assertThrows(
                NoEncontradoException.class,
                () -> actualizarPlatoUseCase.execute(platoId, descripcion, precio)
        );

        verify(platoRepository, never()).actualizarPlato(any());
    }

    @Test
    void actualizarPlato_sinCambios_noActualizaRepositorio() {
        Plato plato1 = new Plato();
        plato1.setId(platoId);
        plato.setDescripcion(descripcion);
        plato.setPrecio(precio);

        when(platoRepository.obtenerPlatoConPropietarioPorId(platoId))
                .thenReturn(Optional.of(plato));

        actualizarPlatoUseCase.execute(platoId, descripcion, precio);

        verify(platoRepository, never()).actualizarPlato(any());
    }
}