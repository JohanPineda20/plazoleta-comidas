package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.UsuarioRequest;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.usecase.usuario.CrearUsuarioUseCase;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
@RequestMapping(value = "/v1/usuarios", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class UsuarioController {

    private final CrearUsuarioUseCase crearUsuarioUseCase;

    @PostMapping
    public ResponseEntity<Usuario> crearUsuario(@RequestBody @Valid UsuarioRequest usuarioRequest) {
        Usuario usuario = crearUsuarioUseCase.execute(usuarioRequest.mapearACommand());
        return ResponseEntity.created(URI.create("/usuarios/" + usuario.getId()))
                .body(usuario);
    }
}