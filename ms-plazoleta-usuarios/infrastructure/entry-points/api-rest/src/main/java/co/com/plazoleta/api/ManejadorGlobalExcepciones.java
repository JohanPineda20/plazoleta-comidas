package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.response.HttpResponse;
import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.security.access.AccessDeniedException;

import java.util.ArrayList;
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

    @ExceptionHandler(AuthenticationException.class)
    @ResponseStatus(HttpStatus.UNAUTHORIZED)
    public HttpResponse<Void> manejarAutenticacion(AuthenticationException e) {
        return HttpResponse.error(MensajesEnum.CREDENCIALES_INVALIDAS);
    }

    @ExceptionHandler(AccessDeniedException.class)
    @ResponseStatus(HttpStatus.FORBIDDEN)
    public HttpResponse<Void> manejarAccesoDenegado(AccessDeniedException e) {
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