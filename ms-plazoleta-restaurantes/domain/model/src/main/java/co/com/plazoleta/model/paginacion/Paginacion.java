package co.com.plazoleta.model.paginacion;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.CamposInvalidosException;

import java.util.ArrayList;
import java.util.List;

public record Paginacion(int pagina, int tamano) {

    private static final int TAMANO_MAXIMO = 100;
    private static final String PAGINA_INVALIDA = "La página debe ser mayor o igual a 0";
    private static final String TAMANO_PAGINA_INVALIDO = "El tamaño de la página debe ser mayor a 0 y menor o igual a " + TAMANO_MAXIMO;

    public Paginacion {
        List<String> errores = new ArrayList<>();

        if (pagina < 0) {
            errores.add(PAGINA_INVALIDA);
        }
        if (tamano < 1 || tamano > TAMANO_MAXIMO) {
            errores.add(TAMANO_PAGINA_INVALIDO);
        }

        if (!errores.isEmpty()) {
            throw new CamposInvalidosException(MensajesEnum.CAMPOS_INVALIDOS, errores);
        }
    }
}