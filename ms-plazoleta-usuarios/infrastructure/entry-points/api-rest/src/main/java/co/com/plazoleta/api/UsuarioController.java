package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.response.HttpResponse;
import co.com.plazoleta.api.dto.request.CrearUsuarioRequest;
import co.com.plazoleta.api.dto.response.UsuarioResponse;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.usecase.usuario.CrearUsuarioUseCase;
import co.com.plazoleta.usecase.usuario.ObtenerUsuarioPorIdUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirements;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@Tag(name = "Usuarios", description = "Operaciones relacionadas con la gestión de usuarios")
@RestController
@RequestMapping(value = "/v1/usuarios", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class UsuarioController {

    private final ObtenerUsuarioPorIdUseCase obtenerUsuarioPorIdUseCase;
    private final CrearUsuarioUseCase crearUsuarioUseCase;

    @Operation(
            summary = "Obtener un usuario por su ID",
            description = "Recupera la información de un usuario por su ID.",
            operationId = "obtenerUsuarioPorId"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Usuario encontrado exitosamente",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = UsuarioResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "401",
            description = "Necesita autenticación para acceder a este recurso",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Usuario no encontrado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Administrador')")
    @GetMapping("/{id}")
    public ResponseEntity<HttpResponse<UsuarioResponse>> obtenerUsuarioPorId(@PathVariable("id") Long id) {
        Usuario usuario = obtenerUsuarioPorIdUseCase.execute(id);
        return ResponseEntity.ok()
                .body(HttpResponse.exitoso(new UsuarioResponse(usuario)));
    }

    @SecurityRequirements
    @Operation(
            summary = "Crear un nuevo usuario",
            description = "Crea usuarios de tipo Propietario, Empleado y Cliente con su correo y clave validando el usuario autenticado, que sean mayores de edad y que no existan previamente en el sistema",
            operationId = "crearUsuario"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Usuario creado exitosamente",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(implementation = UsuarioResponse.class)
            )
    )
    @ApiResponse(
            responseCode = "403",
            description = "Necesita permisos para crear un tipo de usuario específico",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "Usuario debe ser mayor de edad o ya existe en el sistema",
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
    @PostMapping
    public ResponseEntity<HttpResponse<UsuarioResponse>> crearUsuario(@RequestBody @Valid CrearUsuarioRequest crearUsuarioRequest) {
        Usuario usuario = crearUsuarioUseCase.execute(crearUsuarioRequest.mapearACommand());
        return ResponseEntity.created(URI.create("/usuarios/" + usuario.getId()))
                .body(HttpResponse.exitoso(new UsuarioResponse(usuario)));
    }
}