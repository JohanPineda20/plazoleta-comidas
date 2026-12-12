package co.com.plazoleta.model.plato.gateways;

import co.com.plazoleta.model.plato.Plato;
import co.com.plazoleta.model.plato.PlatoConPropietario;

import java.util.Optional;

public interface PlatoRepository {
    Plato guardarPlato(Plato plato);
    Optional<PlatoConPropietario> obtenerPlatoConPropietarioPorId(Long platoId);
    void actualizarPlato(PlatoConPropietario plato);
}
