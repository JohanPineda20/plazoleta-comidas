package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.request.AuthRequest;
import co.com.plazoleta.api.dto.response.AuthResponse;
import co.com.plazoleta.api.dto.response.HttpResponse;
import co.com.plazoleta.usecase.usuario.IniciarSesionUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "Autenticacion", description = "Operaciones relacionadas con la autenticación de usuarios")
@RestController
@RequestMapping(value = "/v1/auth", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class AuthController {

    private final IniciarSesionUseCase iniciarSesionUseCase;

    @SecurityRequirements
    @Operation(
            summary = "Iniciar sesión",
            description = "Inicia sesión con un correo y clave válidos",
            operationId = "iniciarSesion"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Usuario autenticado exitosamente y JWT de acceso generado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = AuthResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "401",
            description = "Credenciales inválidas",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "422",
            description = "Campos inválidos en la solicitud",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PostMapping("/iniciar-sesion")
    public HttpResponse<AuthResponse> iniciarSesion(@RequestBody @Valid AuthRequest authRequest) {
        return HttpResponse.exitoso(new AuthResponse(iniciarSesionUseCase.execute(authRequest.correo(), authRequest.clave())));
    }
}