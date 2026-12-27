package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.request.EntregarPedidoRequest;
import co.com.plazoleta.api.dto.response.HttpResponse;
import co.com.plazoleta.api.dto.response.PedidoResponse;
import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.pedido.PedidoEstadoEnum;
import co.com.plazoleta.usecase.pedido.*;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Pedidos", description = "Operaciones relacionadas con la gestión de pedidos")
@RestController
@RequestMapping(value = "/v1/pedidos", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class PedidoController {

    private final ListarPedidoPorUsuarioAutenticadoUseCase listarPedidoPorUsuarioAutenticadoUseCase;
    private final AsignarPedidoUseCase asignarPedidoUseCase;
    private final PedidoListoUseCase pedidoListoUseCase;
    private final EntregarPedidoUseCase entregarPedidoUseCase;
    private final CancelarPedidoUseCase cancelarPedidoUseCase;

    @Operation(
            summary = "Obtener una lista de pedidos paginada para el usuario autenticado",
            description = "Obtiene una lista de pedidos paginada para el usuario autenticado. La lista puede estar vacía. Puede especificar el número de página y el tamaño de la página mediante los parámetros de consulta 'pagina' y 'tamano' y filtrar por estado",
            operationId = "listarPedidosPorUsuarioAutenticado"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Lista de pedidos obtenida exitosamente"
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
            description = "Necesita permisos de empleado para listar pedidos",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Empleado')")
    @GetMapping
    public HttpResponse<Pagina<PedidoResponse>> listarPedidosPorUsuarioAutenticado(@RequestParam(name = "pagina", defaultValue = "0") int pagina,
                                                                                   @RequestParam(name = "tamano", defaultValue = "10") int tamano,
                                                                                   @RequestParam(name = "estado", required = false) PedidoEstadoEnum estado) {
        Pagina<Pedido> pedidos = listarPedidoPorUsuarioAutenticadoUseCase.execute(new Paginacion(pagina, tamano), estado);
        return HttpResponse.exitoso(pedidos.mapear(PedidoResponse::new));

    }

    @Operation(
            summary = "Asignar un pedido a un empleado",
            description = "Asigna un pedido a un empleado autenticado validando que el pedido exista, pertenezca al restaurante del empleado y que esté en estado pendiente",
            operationId = "asignarPedido"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Pedido asignado exitosamente sin contenido en la respuesta"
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
            description = "Necesita ser empleado del restaurante del pedido para asignarlo",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Pedido no encontrado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "El pedido no puede ser asignado porque no está en estado pendiente o ya fue asignado a otro empleado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Empleado')")
    @PatchMapping("/{id}")
    public ResponseEntity<Void> asignarPedido(@PathVariable("id") Long id) {
        asignarPedidoUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Marcar un pedido como listo",
            description = "Marca un pedido como listo validando que el pedido exista, pertenezca al empleado autenticado y que esté en estado en preparacion",
            operationId = "marcarPedidoComoListo"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Pedido marcado como listo exitosamente sin contenido en la respuesta"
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
            description = "Necesita ser empleado del pedido para marcarlo como listo",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Pedido no encontrado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "El pedido no puede ser marcado como listo porque no está en estado en preparacion o ya fue marcado como listo",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Empleado')")
    @PatchMapping("/{id}/listo")
    public ResponseEntity<Void> marcarPedidoComoListo(@PathVariable("id") Long id) {
        pedidoListoUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Entregar un pedido al cliente",
            description = "Entrega un pedido al cliente validando que el pedido exista, pertenezca al restaurante del empleado autenticado, esté en estado listo y que el pin proporcionado sea correcto",
            operationId = "entregarPedido"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Pedido entregado exitosamente sin contenido en la respuesta"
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
            description = "Necesita ser empleado del restaurante del pedido para entregarlo",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Pedido no encontrado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "El pedido no puede ser entregado porque no está en estado listo, el pin es incorrecto o ya fue entregado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Empleado')")
    @PatchMapping("/{id}/entregar")
    public ResponseEntity<Void> entregarPedido(@PathVariable("id") Long id,
                                               @RequestBody EntregarPedidoRequest request) {
        entregarPedidoUseCase.execute(id, request.pin());
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Cancelar un pedido",
            description = "Cancela un pedido validando que el pedido exista, esté en estado pendiente y el cliente autenticado sea el dueño del pedido",
            operationId = "cancelarPedido"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Pedido cancelado exitosamente sin contenido en la respuesta"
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
            description = "Necesita ser cliente del pedido para cancelarlo",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Pedido no encontrado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "El pedido no puede ser cancelado porque no está en estado pendiente o ya fue cancelado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Cliente')")
    @PatchMapping("/{id}/cancelar")
    public ResponseEntity<Void> cancelarPedido(@PathVariable("id") Long id) {
        cancelarPedidoUseCase.execute(id);
        return ResponseEntity.noContent().build();
    }
}