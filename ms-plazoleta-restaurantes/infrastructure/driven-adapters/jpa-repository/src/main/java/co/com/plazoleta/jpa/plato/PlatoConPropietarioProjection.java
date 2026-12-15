package co.com.plazoleta.jpa.plato;

import co.com.plazoleta.model.plato.PlatoConPropietario;

public interface PlatoConPropietarioProjection {
    PlatoEntity getPlato();
    Long getPropietarioId();

    default PlatoConPropietario convertirADominio() {
        PlatoEntity platoEntity = getPlato();
        return new PlatoConPropietario(
                platoEntity.getId(),
                platoEntity.getDescripcion(),
                platoEntity.getPrecio(),
                getPropietarioId(),
                platoEntity.getActivo()
        );
    }
}
