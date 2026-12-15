package co.com.plazoleta.model.paginacion;

import java.util.List;
import java.util.function.Function;

public record Pagina<T>(
        List<T> contenido,
        int pagina,
        int tamano,
        long totalElementos,
        int totalPaginas
) {

    public <R> Pagina<R> mapear(Function<T, R> mapeador) {
        List<R> contenidoMapeado = contenido.stream()
                .map(mapeador)
                .toList();
        return new Pagina<>(
                contenidoMapeado,
                this.pagina,
                this.tamano,
                this.totalElementos,
                this.totalPaginas
        );
    }
}