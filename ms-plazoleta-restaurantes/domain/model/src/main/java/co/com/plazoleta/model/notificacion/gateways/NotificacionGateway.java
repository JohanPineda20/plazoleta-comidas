package co.com.plazoleta.model.notificacion.gateways;

public interface NotificacionGateway {
    void enviarNotificacion(String telefono, String mensaje);
}
