package co.com.plazoleta.snssender;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ServicioExternoException;
import co.com.plazoleta.model.notificacion.Notificacion;
import co.com.plazoleta.model.notificacion.gateways.NotificacionGateway;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import software.amazon.awssdk.core.exception.SdkClientException;
import software.amazon.awssdk.services.sns.SnsClient;
import software.amazon.awssdk.services.sns.model.PublishRequest;
import software.amazon.awssdk.services.sns.model.PublishResponse;
import software.amazon.awssdk.services.sns.model.SnsException;

@Slf4j
@Service
@RequiredArgsConstructor
public class SnsNotificacionAdapter implements NotificacionGateway {

    private final SnsClient snsClient;

    @Override
    public void enviarMensaje(Notificacion notificacion) {
        String telefono = notificacion.getTelefono();
        String mensaje = notificacion.getMensaje();
        PublishRequest request = PublishRequest.builder()
                .phoneNumber(telefono.startsWith("+") ? telefono : "+57" + telefono)
                .message(mensaje)
                .build();
        try {
            PublishResponse response = snsClient.publish(request);
            log.info("SMS enviado correctamente. MessageId: {}, Telefono: {}", response.messageId(), telefono);
        } catch (SdkClientException e) {
            log.error("Error de conexión con AWS SNS: {}", e.getMessage());
            throw ServicioExternoException.builder()
                    .estado(503)
                    .codigo(MensajesEnum.ERROR_SERVICIO_EXTERNO.name())
                    .descripcion(MensajesEnum.ERROR_SERVICIO_EXTERNO.getMensaje())
                    .build();

        } catch (SnsException e) {
            int statusCode = e.statusCode();
            String awsErrorCode = e.awsErrorDetails() != null ? e.awsErrorDetails().errorCode() : "UNKNOWN";
            String awsMessage = e.awsErrorDetails() != null ? e.awsErrorDetails().errorMessage() : e.getMessage();

            log.error("Error de AWS SNS [HTTP {} - {}]: {}", statusCode, awsErrorCode, awsMessage);

            throw ServicioExternoException.builder()
                    .estado(statusCode)
                    .codigo(MensajesEnum.ERROR_SERVICIO_EXTERNO.name())
                    .descripcion(MensajesEnum.ERROR_SERVICIO_EXTERNO.getMensaje())
                    .build();
        }
    }
}