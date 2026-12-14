package co.com.plazoleta.model.usuario;

import co.com.plazoleta.model.rol.RolEnum;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UsuarioAutenticado {
    private Long id;
    private String correo;
    private RolEnum rol;
    private String token;
}
