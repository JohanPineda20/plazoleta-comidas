package co.com.plazoleta.usecase.usuario;

import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class IniciarSesionUseCaseTest {

    @Mock
    private AutenticadorGateway autenticadorGateway;

    @InjectMocks
    private IniciarSesionUseCase iniciarSesionUseCase;

    @Test
    void iniciarSesion_Exitoso() {
        String correo = "UsEr@example.com";
        String clave = "password123";
        String token = "token123";

        when(autenticadorGateway.generarSesion(correo.trim().toLowerCase(), clave))
                .thenReturn(token);

        String tokenGenerado = iniciarSesionUseCase.execute(correo, clave);

        assertEquals(token, tokenGenerado);
        verify(autenticadorGateway).generarSesion(correo.trim().toLowerCase(), clave);
    }
}