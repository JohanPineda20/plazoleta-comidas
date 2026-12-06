package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.ApiResponse;
import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class ManejadorGlobalExcepciones {

    @ExceptionHandler(ConflictoException.class)
    @ResponseStatus(HttpStatus.CONFLICT)
    public ApiResponse<Void> manejarConflicto(ConflictoException e) {
        return ApiResponse.error(e.getMensajesEnum());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseStatus(HttpStatus.UNPROCESSABLE_CONTENT)
    public ApiResponse<Void> manejarArgumentosNoValidos(MethodArgumentNotValidException e) {
        List<String> campos = new ArrayList<>();
        for (FieldError campo : e.getBindingResult().getFieldErrors()) {
            campos.add(campo.getDefaultMessage());
        }
        return ApiResponse.error(MensajesEnum.CAMPOS_INVALIDOS, campos);
    }
}