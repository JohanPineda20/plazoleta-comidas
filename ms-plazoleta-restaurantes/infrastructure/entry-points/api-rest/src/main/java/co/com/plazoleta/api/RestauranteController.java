package co.com.plazoleta.api;

import co.com.plazoleta.api.dto.request.CrearEmpleadoRequest;
import co.com.plazoleta.api.dto.request.CrearPedidoRequest;
import co.com.plazoleta.api.dto.request.CrearPlatoRequest;
import co.com.plazoleta.api.dto.request.CrearRestauranteRequest;
import co.com.plazoleta.api.dto.response.HttpResponse;
import co.com.plazoleta.api.dto.response.PedidoResponse;
import co.com.plazoleta.api.dto.response.PlatoResponse;
import co.com.plazoleta.api.dto.response.RestauranteResponse;
import co.com.plazoleta.model.paginacion.Pagina;
import co.com.plazoleta.model.paginacion.Paginacion;
import co.com.plazoleta.model.pedido.Pedido;
import co.com.plazoleta.model.plato.PlatoDetalle;
import co.com.plazoleta.model.restaurante.RestauranteDetalle;
import co.com.plazoleta.model.restaurante.RestauranteListado;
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

@Tag(name = "Restaurantes", description = "Operaciones relacionadas con la gestión de restaurantes")
@RestController
@RequestMapping(value = "/v1/restaurantes", produces = MediaType.APPLICATION_JSON_VALUE)
@RequiredArgsConstructor
public class RestauranteController {

    private final CrearRestauranteUseCase crearRestauranteUseCase;
    private final CrearPlatoUseCase crearPlatoUseCase;
    private final CrearEmpleadoUseCase crearEmpleadoUseCase;
    private final ListarRestaurantesUseCase listarRestaurantesUseCase;
    private final ListarPlatosPorRestauranteUseCase listarPlatosPorRestauranteUseCase;
    private final CrearPedidoUseCase crearPedidoUseCase;

    @Operation(
            summary = "Obtener una lista de restaurantes paginada",
            description = "Obtiene una lista de restaurantes paginada. La lista puede estar vacía. Puede especificar el número de página y el tamaño de la página mediante los parámetros de consulta 'pagina' y 'tamano'.",
            operationId = "listarRestaurantes"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Lista de restaurantes paginada obtenida exitosamente"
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
            description = "Necesita permisos de cliente para listar restaurantes",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Cliente')")
    @GetMapping
    public ResponseEntity<HttpResponse<Pagina<RestauranteResponse>>> listarRestaurantes(@RequestParam(name = "pagina", defaultValue = "0") int pagina,
                                                                                        @RequestParam(name = "tamano", defaultValue = "20") int tamano) {
        Pagina<RestauranteListado> paginaRestaurantes = listarRestaurantesUseCase.execute(new Paginacion(pagina, tamano));
        return ResponseEntity.ok().body(
                HttpResponse.exitoso(paginaRestaurantes.mapear(RestauranteResponse::new))
        );
    }

    @Operation(
            summary = "Obtener una lista de platos de un restaurante paginada",
            description = "Obtiene una lista de platos de un restaurante paginada. La lista puede estar vacia. Puede especificar el número de página y el tamaño de la página mediante los parámetros de consulta 'pagina' y 'tamano' y filtrar por categoria mediante el parámetro de consulta 'categoriaId'",
            operationId = "listarPlatosDeRestaurante"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Lista de platos de un restaurante paginada obtenida exitosamente"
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
            description = "Necesita permisos de cliente para listar platos de un restaurante",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Cliente')")
    @GetMapping("/{id}/platos")
    public ResponseEntity<HttpResponse<Pagina<PlatoResponse>>> listarPlatosRestaurante(@PathVariable("id") Long id,
                                                                                       @RequestParam(name = "pagina", defaultValue = "0") int pagina,
                                                                                       @RequestParam(name = "tamano", defaultValue = "20") int tamano,
                                                                                       @RequestParam(name = "categoriaId", required = false) Long categoriaId) {
        Pagina<PlatoDetalle> paginaPlatos = listarPlatosPorRestauranteUseCase.execute(id, new Paginacion(pagina, tamano), categoriaId);
        return ResponseEntity.ok().body(
                HttpResponse.exitoso(paginaPlatos.mapear(PlatoResponse::new))
        );
    }

    @Operation(
            summary = "Crear un nuevo Restaurante",
            description = "Crea restaurantes asociados a un propietario existente en el sistema validando que el usuario sea propietario y que no tenga un restaurante registrado previamente.",
            operationId = "crearRestaurante"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Restaurante creado exitosamente"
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
            description = "Necesita permisos de administrador para crear un restaurante",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Usuario no encontrado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "El usuario debe ser propietario o ya tiene un restaurante registrado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "422",
            description = "Campos inválidos en la solicitud",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Administrador')")
    @PostMapping
    public ResponseEntity<HttpResponse<RestauranteResponse>> crearRestaurante(@RequestBody @Valid CrearRestauranteRequest crearRestauranteRequest) {
        RestauranteDetalle restaurante = crearRestauranteUseCase.execute(crearRestauranteRequest.mapearACommand());
        return ResponseEntity.created(URI.create("/restaurantes/" + restaurante.getId()))
                .body(HttpResponse.exitoso(new RestauranteResponse(restaurante)));
    }

    @Operation(
            summary = "Crear un nuevo Plato",
            description = "Crea platos asociados a un restaurante existente en el sistema validando que el restaurante pertenezca al propietario que está creando el plato.",
            operationId = "crearPlato"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Plato creado exitosamente"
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
            description = "Necesita ser propietario del restaurante para crear un plato",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Categoria o restaurante no encontrado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "Ya existe un plato con el mismo nombre y categoria en el restaurante",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "422",
            description = "Campos inválidos en la solicitud",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Propietario')")
    @PostMapping("/{id}/platos")
    public ResponseEntity<HttpResponse<PlatoResponse>> crearPlato(@PathVariable("id") Long id,
                                                                  @RequestBody @Valid CrearPlatoRequest crearPlatoRequest) {
        PlatoDetalle plato = crearPlatoUseCase.execute(crearPlatoRequest.mapearADominio(id));
        return ResponseEntity.created(URI.create("/restaurantes/" + id + "/platos/" + plato.getId()))
                .body(HttpResponse.exitoso(new PlatoResponse(plato)));
    }

    @Operation(
            summary = "Crear un pedido",
            description = "Crea un pedido asociado a un restaurante existente en el sistema validando que los platos existan, pertenezcan al restaurante y que el cliente no tenga un pedido en proceso",
            operationId = "crearPedido"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Pedido creado exitosamente"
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
            description = "Necesita ser cliente para crear un pedido",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Restaurante o plato no encontrado",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "409",
            description = "El cliente ya tiene un pedido en proceso, el plato no pertenece al restaurante o hay platos duplicados en el pedido",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @ApiResponse(
            responseCode = "422",
            description = "Campos inválidos en la solicitud",
            content = @Content(
                    mediaType = MediaType.APPLICATION_JSON_VALUE,
                    schema = @Schema(ref = "#/components/schemas/RespuestaError")
            )
    )
    @PreAuthorize("hasAuthority('Cliente')")
    @PostMapping("/{id}/pedidos")
    public ResponseEntity<HttpResponse<PedidoResponse>> crearPedido(@PathVariable("id") Long id,
                                                                    @RequestBody @Valid CrearPedidoRequest crearPedidoRequest) {
        Pedido pedido = crearPedidoUseCase.execute(id, crearPedidoRequest.mapearADominio());
        return ResponseEntity.created(URI.create("/restaurantes/" + id + "/pedidos/" + pedido.getId()))
                .body(HttpResponse.exitoso(new PedidoResponse(pedido)));
    }

    @Hidden
    @PreAuthorize("hasAuthority('Propietario')")
    @PostMapping("/{id}/empleados")
    public ResponseEntity<Void> crearEmpleado(@PathVariable("id") Long id,
                                              @RequestBody @Valid CrearEmpleadoRequest crearEmpleadoRequest) {
        Long empleadoId = crearEmpleadoRequest.empleadoId();
        crearEmpleadoUseCase.execute(id, empleadoId);
        return ResponseEntity.created(URI.create("/restaurantes/" + id + "/empleados/" + empleadoId))
                .build();
    }
}