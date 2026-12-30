package co.com.plazoleta.model.trazabilidad.gateways;

import co.com.plazoleta.model.eventos.CambiarEstadoEvento;

public interface TrazabilidadGateway {
    void registrarTrazabilidad(CambiarEstadoEvento evento);
}
