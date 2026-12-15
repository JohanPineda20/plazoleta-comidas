package co.com.plazoleta.usecase.plato;

import co.com.plazoleta.model.excepciones.AutorizacionException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.plato.PlatoConPropietario;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;


@ExtendWith(MockitoExtension.class)
class CambiarEstadoPlatoUseCaseTest {

    @Mock
    private PlatoRepository platoRepository;

    @Mock
    private AutenticadorGateway autenticadorGateway;

    @InjectMocks
    private CambiarEstadoPlatoUseCase cambiarEstadoPlatoUseCase;

    private final Long platoId = 1L;

    @Test
    void cambiarEstadoPlato_debeCambiarEstado_cuandoEsPropietario() {
        var plato = crearPlato();
        var usuarioAutenticado = crearUsuario();
        when(platoRepository.obtenerPlatoConPropietarioPorId(platoId)).thenReturn(Optional.of(plato));
        when(autenticadorGateway.obtenerUsuarioAutenticado()).thenReturn(usuarioAutenticado);

        cambiarEstadoPlatoUseCase.execute(platoId);

        assertFalse(plato.getActivo());
        verify(platoRepository).obtenerPlatoConPropietarioPorId(platoId);
        verify(autenticadorGateway).obtenerUsuarioAutenticado();
        verify(platoRepository).actualizarPlato(plato);
    }

    @Test
    void cambiarEstadoPlato_debeLanzarNoEncontradoException_cuandoPlatoNoExiste() {
        when(platoRepository.obtenerPlatoConPropietarioPorId(platoId))
                .thenReturn(Optional.empty());

        assertThrows(
                NoEncontradoException.class,
                () -> cambiarEstadoPlatoUseCase.execute(platoId)
        );

        verify(platoRepository).obtenerPlatoConPropietarioPorId(platoId);
        verify(platoRepository, never()).actualizarPlato(any());
        verifyNoInteractions(autenticadorGateway);
    }

    @Test
    void cambiarEstadoPlato_noDebeCambiarEstado_cuandoUsuarioNoEsPropietario() {
        var plato = crearPlato();
        plato.setPropietarioId(2L);
        var usuarioAutenticado = crearUsuario();
        when(platoRepository.obtenerPlatoConPropietarioPorId(platoId))
                .thenReturn(Optional.of(plato));
        when(autenticadorGateway.obtenerUsuarioAutenticado())
                .thenReturn(usuarioAutenticado);

        assertThrows(
                AutorizacionException.class,
                () -> cambiarEstadoPlatoUseCase.execute(platoId)
        );

        verify(platoRepository, never()).actualizarPlato(any());
    }

    private PlatoConPropietario crearPlato() {
        return new PlatoConPropietario(platoId, null, null, 1L, true);
    }

    private UsuarioAutenticado crearUsuario() {
        return new UsuarioAutenticado(1L, null, null, null);
    }
}
