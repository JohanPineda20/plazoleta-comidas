package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.response.HttpResponse;
import co.com.plazoleta.api.dto.response.PedidoResponse;
import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoEstadoEnum;
import co.com.plazoleta.usecase.pedido.ListarPedidoPorUsuarioAutenticadoUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/v1/pedidos", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class PedidoController {

    private final ListarPedidoPorUsuarioAutenticadoUseCase listarPedidoPorUsuarioAutenticadoUseCase;

    @GetMapping
    public HttpResponse<Pagina<PedidoResponse>> listarPedidosPorUsuarioAutenticado(@RequestParam(name = "pagina", defaultValue = "0") int pagina,
                                                                                   @RequestParam(name = "tamano", defaultValue = "10") int tamano,
                                                                                   @RequestParam(name = "estado", required = false) PedidoEstadoEnum estado) {
        Pagina<Pedido> pedidos = listarPedidoPorUsuarioAutenticadoUseCase.execute(new Paginacion(pagina, tamano), estado);
        return HttpResponse.exitoso(pedidos.mapear(PedidoResponse::new));

    }

}