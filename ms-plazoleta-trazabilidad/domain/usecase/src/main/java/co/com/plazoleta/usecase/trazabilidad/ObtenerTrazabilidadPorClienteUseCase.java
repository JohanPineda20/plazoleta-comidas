package co.com.plazoleta.usecase.trazabilidad;

import co.com.plazoleta.model.trazabilidad.Trazabilidad;
import co.com.plazoleta.model.trazabilidad.gateways.TrazabilidadGateway;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import co.com.plazoleta.model.usuario.gateways.AutenticadorGateway;
import lombok.RequiredArgsConstructor;

import java.util.List;

@RequiredArgsConstructor
public class ObtenerTrazabilidadPorClienteUseCase {

    private final AutenticadorGateway autenticadorGateway;
    private final TrazabilidadGateway trazabilidadGateway;

    public List<Trazabilidad> execute() {
        UsuarioAutenticado cliente = autenticadorGateway.obtenerUsuarioAutenticado();
        return trazabilidadGateway.obtenerTrazabilidadesPorCliente(cliente.getId());
    }
}
