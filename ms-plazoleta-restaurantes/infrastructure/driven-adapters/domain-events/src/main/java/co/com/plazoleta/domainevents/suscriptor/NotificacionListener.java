package co.com.plazoleta.domainevents.suscriptor;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.eventos.NotificacionEvento;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.notificacion.gateways.NotificacionGateway;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.gateways.UsuarioGateway;
import lombok.RequiredArgsConstructor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;
import org.springframework.transaction.event.TransactionalEventListener;

@Component
@RequiredArgsConstructor
public class NotificacionListener {

   private final UsuarioGateway usuarioGateway;
   private final NotificacionGateway notificationGateway;

   @Async
   @TransactionalEventListener
    public void manejarNotificacionEvento(NotificacionEvento evento) {
        Usuario usuario = usuarioGateway.obtenerUsuarioPorIdOError(evento.usuarioId());
        notificationGateway.enviarNotificacion(usuario.getCelular(), evento.mensaje());
    }


}
