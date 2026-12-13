package co.com.plazoleta.model.restaurante;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.AutorizacionException;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import lombok.Builder;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

@Getter
@AllArgsConstructor
@Builder(toBuilder = true)
public class Restaurante {
    private Long id;
    private String nombre;
    private String nit;
    private String direccion;
    private String telefono;
    private String urlLogo;
    private Long propietarioId;

    public void validarPropietario(UsuarioAutenticado usuarioAutenticado) {
        if (!Objects.equals(usuarioAutenticado.getId(), propietarioId))
            throw new AutorizacionException(MensajesEnum.ACCESO_DENEGADO);
    }
}