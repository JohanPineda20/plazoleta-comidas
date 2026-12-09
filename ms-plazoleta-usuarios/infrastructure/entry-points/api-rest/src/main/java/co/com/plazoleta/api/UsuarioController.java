package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.HttpResponse;
import co.com.plazoleta.api.dto.UsuarioRequest;
import co.com.plazoleta.api.dto.UsuarioResponse;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.usecase.usuario.CrearUsuarioUseCase;
import co.com.plazoleta.usecase.usuario.ObtenerUsuarioPorIdUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@Tag(name = "Usuarios", description = "Operaciones relacionadas con la gestión de usuarios")
@RestController
@RequestMapping(value = "/v1/usuarios", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class UsuarioController {

    private final ObtenerUsuarioPorIdUseCase obtenerUsuarioPorIdUseCase;
    private final CrearUsuarioUseCase crearUsuarioUseCase;

    @GetMapping("/{id}")
    public ResponseEntity<HttpResponse<UsuarioResponse>> obtenerUsuarioPorId(@PathVariable("id") Long id) {
        Usuario usuario = obtenerUsuarioPorIdUseCase.execute(id);
        return ResponseEntity.ok()
                .body(HttpResponse.exitoso(new UsuarioResponse(usuario)));
    }

    @Operation(
            summary = "Crear un nuevo usuario",
            description = "Crea usuarios de tipo Propietario con su correo y clave validando que sean mayores de edad y que no existan previamente en el sistema.",
            operationId = "crearUsuario"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Usuario creado exitosamente",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = Usuario.class)
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "Usuario debe ser mayor de edad o ya existe en el sistema",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = HttpResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "422",
            description = "Campos inválidos en la solicitud",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = HttpResponse.class)
            )
    )
    @PostMapping
    public ResponseEntity<HttpResponse<UsuarioResponse>> crearUsuario(@RequestBody @Valid UsuarioRequest usuarioRequest) {
        Usuario usuario = crearUsuarioUseCase.execute(usuarioRequest.mapearACommand());
        return ResponseEntity.created(URI.create("/usuarios/" + usuario.getId()))
                .body(HttpResponse.exitoso(new UsuarioResponse(usuario)));
    }
}