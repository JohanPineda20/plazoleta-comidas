package co.com.plazoleta.usecase.trazabilidad;

import co.com.plazoleta.model.trazabilidad.Trazabilidad;
import co.com.plazoleta.model.trazabilidad.gateways.TrazabilidadGateway;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class RegistrarTrazabilidadUseCase {

    private final TrazabilidadGateway trazabilidadGateway;

    public void execute(Trazabilidad trazabilidad) {
        trazabilidadGateway.registrarTrazabilidad(trazabilidad);
    }
}
