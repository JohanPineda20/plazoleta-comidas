package co.com.plazoleta.model.trazabilidad.gateways;

import co.com.plazoleta.model.trazabilidad.Trazabilidad;

import java.util.List;

public interface TrazabilidadGateway {
    void registrarTrazabilidad(Trazabilidad trazabilidad);
    List<Trazabilidad> obtenerTrazabilidadesPorCliente(Long clienteId);
}
