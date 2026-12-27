package co.com.plazoleta.model.pedido.gateways;

public interface GeneradorPinGateway {
    String generar();
    void validar(String pin);
}
