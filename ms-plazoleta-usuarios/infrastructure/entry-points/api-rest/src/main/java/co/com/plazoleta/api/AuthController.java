package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.request.AuthRequest;
import co.com.plazoleta.api.dto.response.AuthResponse;
import co.com.plazoleta.api.dto.response.HttpResponse;
import co.com.plazoleta.usecase.usuario.IniciarSesionUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/v1/auth", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class AuthController {

    private final IniciarSesionUseCase iniciarSesionUseCase;

    @PostMapping("/iniciar-sesion")
    public HttpResponse<AuthResponse> iniciarSesion(@RequestBody @Valid AuthRequest authRequest) {
        return HttpResponse.exitoso(new AuthResponse(iniciarSesionUseCase.execute(authRequest.correo(), authRequest.clave())));
    }
}
