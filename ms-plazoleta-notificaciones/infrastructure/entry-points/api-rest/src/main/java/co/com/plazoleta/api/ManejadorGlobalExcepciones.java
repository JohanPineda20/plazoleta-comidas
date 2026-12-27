package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.response.HttpResponse;
import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ServicioExternoException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class ManejadorGlobalExcepciones {

    @ExceptionHandler(ServicioExternoException.class)
    public ResponseEntity<HttpResponse<Void>> manejarServicioExterno(ServicioExternoException e) {
        return ResponseEntity.status(e.getEstado())
                .body(HttpResponse.error(e.getCodigo(), e.getDescripcion(), null));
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