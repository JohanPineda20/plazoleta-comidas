package co.com.plazoleta.domainevents.suscriptor;

import co.com.plazoleta.model.eventos.CambiarEstadoEvento;
import co.com.plazoleta.model.eventos.CancelarPedidoRechazadoEvento;
import co.com.plazoleta.model.notificacion.gateways.NotificacionGateway;
import co.com.plazoleta.model.trazabilidad.gateways.TrazabilidadGateway;
import co.com.plazoleta.model.usuario.gateways.UsuarioGateway;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Slf4j
@Component
@RequiredArgsConstructor
public class NotificacionListener {

    private final UsuarioGateway usuarioGateway;
    private final NotificacionGateway notificationGateway;
    private final TrazabilidadGateway trazabilidadGateway;

    @Async
    @EventListener
    public void manejarCancelarPedidoRechazadoEvento(CancelarPedidoRechazadoEvento evento) {
        log.info("Manejando notificación de evento: {}", evento);
        consultarYEnviarSms(evento.usuarioId(), evento.mensaje());
    }

    @Async
    @TransactionalEventListener(condition = "#evento.mensaje() != null")
    public void manejarCambiarEstadoEvento(CambiarEstadoEvento evento) {
        log.info("Manejando notificación de evento: {}", evento);
        consultarYEnviarSms(evento.clienteId(), evento.mensaje());
    }

    @Async
    @TransactionalEventListener
    public void manejarCambioEstadoEvento(CambiarEstadoEvento evento) {
        try {
            trazabilidadGateway.registrarTrazabilidad(evento);
        } catch (Exception e) {
            log.error("Error registrando trazabilidad para el pedido {}: {}", evento.pedidoId(), e.getMessage(), e);
        }
    }

    private void consultarYEnviarSms(Long usuarioId, String mensaje) {
        try {
            var usuario = usuarioGateway.obtenerUsuarioPorIdOError(usuarioId);
            notificationGateway.enviarNotificacion(usuario.getCelular(), mensaje);
        } catch (Exception e) {
            log.error("Error enviando SMS al cliente {}: {}", usuarioId, e.getMessage(), e);
        }
    }
}