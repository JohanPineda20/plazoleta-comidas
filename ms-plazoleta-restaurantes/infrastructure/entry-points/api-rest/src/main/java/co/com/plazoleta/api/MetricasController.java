package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.request.CrearEmpleadoRequest;
import co.com.plazoleta.api.dto.request.CrearPedidoRequest;
import co.com.plazoleta.api.dto.request.CrearPlatoRequest;
import co.com.plazoleta.api.dto.request.CrearRestauranteRequest;
import co.com.plazoleta.api.dto.response.HttpResponse;
import co.com.plazoleta.api.dto.response.PedidoResponse;
import co.com.plazoleta.api.dto.response.PlatoResponse;
import co.com.plazoleta.api.dto.response.RestauranteResponse;
import co.com.plazoleta.model.metricas.RankingEmpleados;
import co.com.plazoleta.model.metricas.TiempoPedidosEntregado;
import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.plato.PlatoDetalle;
import co.com.plazoleta.model.restaurante.RestauranteDetalle;
import co.com.plazoleta.model.restaurante.RestauranteListado;
import co.com.plazoleta.usecase.metricas.ObtenerRankingEmpleadosUseCase;
import co.com.plazoleta.usecase.metricas.ObtenerTiempoPedidosEntregadoUseCase;
import co.com.plazoleta.usecase.pedido.CrearPedidoUseCase;
import co.com.plazoleta.usecase.plato.CrearPlatoUseCase;
import co.com.plazoleta.usecase.plato.ListarPlatosPorRestauranteUseCase;
import co.com.plazoleta.usecase.restaurante.CrearEmpleadoUseCase;
import co.com.plazoleta.usecase.restaurante.CrearRestauranteUseCase;
import co.com.plazoleta.usecase.restaurante.ListarRestaurantesUseCase;
import io.swagger.v3.oas.annotations.Hidden;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@Tag(name = "Metricas", description = "Operaciones relacionadas con la gestión de métricas")
@RestController
@RequestMapping(value = "/v1/metricas", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class MetricasController {

    private final ObtenerTiempoPedidosEntregadoUseCase obtenerTiempoPedidosEntregadoUseCase;
    private final ObtenerRankingEmpleadosUseCase obtenerRankingEmpleadosUseCase;

    @Operation(
            summary = "Obtener una lista paginada de pedidos entregados con su tiempo de entrega",
            description = "Obtiene una lista de pedidos entregados con su tiempo de entrega. La lista puede estar vacía. Puede especificar el número de página y el tamaño de la página mediante los parámetros de consulta 'pagina' y 'tamano'.",
            operationId = "listarPedidosEntregadosConTiempo"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Lista de pedidos entregados con su tiempo de entrega obtenida exitosamente"
    )
    @ApiResponse(
            responseCode = "401",
            description = "Necesita autenticación para acceder a este recurso",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "403",
            description = "Necesita permisos de propietario para listar pedidos entregados",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Propietario')")
    @GetMapping("/pedidos-entregados")
    public HttpResponse<Pagina<TiempoPedidosEntregado>> obtenerTiempoPedidosEntregado(@RequestParam(name = "pagina", defaultValue = "0") int pagina,
                                                                                      @RequestParam(name = "tamano", defaultValue = "20") int tamano) {
        return HttpResponse.exitoso(obtenerTiempoPedidosEntregadoUseCase.execute(new Paginacion(pagina, tamano)));
    }

    @Operation(
            summary = "Obtener el ranking de empleados basado en el tiempo promedio de entrega de pedidos",
            description = "Obtiene el ranking de empleados basado en el tiempo promedio de entrega de pedidos",
            operationId = "obtenerRankingEmpleados"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Lista de empleados con su tiempo promedio de entrega obtenida exitosamente"
    )
    @ApiResponse(
            responseCode = "401",
            description = "Necesita autenticación para acceder a este recurso",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "403",
            description = "Necesita permisos de propietario para obtener el ranking de empleados",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Propietario')")
    @GetMapping("/ranking-empleados")
    public HttpResponse<List<RankingEmpleados>> obtenerRankingEmpleados() {
        return HttpResponse.exitoso(obtenerRankingEmpleadosUseCase.execute());
    }
}