package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.response.HttpResponse;
import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.AutorizacionException;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.excepciones.ServicioExternoException;
import io.github.resilience4j.circuitbreaker.CallNotPermittedException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.security.access.AccessDeniedException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@RestControllerAdvice
public class ManejadorGlobalExcepciones {

    @ExceptionHandler(ConflictoException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public HttpResponse<Void> manejarConflicto(ConflictoException e) {
        return HttpResponse.error(e.getMensajesEnum());
    }

    @ExceptionHandler(NoEncontradoException.class)
    @ResponseStatus(HttpStatus.NOT_FOUND)
    public HttpResponse<Void> manejarNoEncontrado(NoEncontradoException e) {
        return HttpResponse.error(e.getMensajesEnum());
    }

    @ExceptionHandler(ServicioExternoException.class)
    public ResponseEntity<HttpResponse<Void>> manejarServicioExterno(ServicioExternoException e) {
        return ResponseEntity.status(e.getEstado())
                .body(HttpResponse.error(e.getCodigo(), e.getDescripcion(), e.getCampos()));
    }

    @ExceptionHandler(CallNotPermittedException.class)
    @ResponseStatus(HttpStatus.SERVICE_UNAVAILABLE)
    public HttpResponse<Void> manejarCircuitBreakerAbierto(CallNotPermittedException e) {
        return HttpResponse.error(MensajesEnum.ERROR_SERVICIO_EXTERNO, Collections.singletonList(e.getCausingCircuitBreakerName()));
    }

    @ExceptionHandler(AuthenticationException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public HttpResponse<Void> manejarAutenticacion(AuthenticationException e) {
        return HttpResponse.error(MensajesEnum.CREDENCIALES_INVALIDAS);
    }

    @ExceptionHandler({AccessDeniedException.class, AutorizacionException.class})
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public HttpResponse<Void> manejarAccesoDenegado(RuntimeException e) {
        return HttpResponse.error(MensajesEnum.ACCESO_DENEGADO);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    public HttpResponse<Void> manejarCamposInvalidos(MethodArgumentNotValidException e) {
        List<String> campos = new ArrayList<>();
        for (FieldError campo : e.getBindingResult().getFieldErrors()) {
            campos.add(campo.getDefaultMessage());
        }
        return HttpResponse.error(MensajesEnum.CAMPOS_INVALIDOS, campos);
    }
}