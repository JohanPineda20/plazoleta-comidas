package co.com.plazoleta.jpa.plato;

import co.com.plazoleta.jpa.categoria.CategoriaJpaRepository;
import co.com.plazoleta.jpa.restaurante.RestauranteJpaRepository;
import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.ConflictoException;
import co.com.plazoleta.model.excepciones.NoEncontradoException;
import co.com.plazoleta.model.plato.Plato;
import co.com.plazoleta.model.plato.PlatoConPropietario;
import co.com.plazoleta.model.plato.gateways.PlatoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class PlatoRepositoryAdapter implements PlatoRepository {

    private final PlatoJpaRepository platoJpaRepository;
    private final CategoriaJpaRepository categoriaJpaRepository;
    private final RestauranteJpaRepository restauranteJpaRepository;

    @Override
    public Plato guardarPlato(Plato plato) {
        try {
            PlatoEntity platoEntity = new PlatoEntity(
                    plato,
                    categoriaJpaRepository.getReferenceById(plato.getCategoriaId()),
                    restauranteJpaRepository.getReferenceById(plato.getRestauranteId())
            );
            PlatoEntity platoEntityCreado = platoJpaRepository.saveAndFlush(platoEntity);
            return platoEntityCreado.convertirADominio();
        } catch (DataIntegrityViolationException _) {
            throw new ConflictoException(MensajesEnum.PLATO_YA_EXISTE);
        }
    }

    @Override
    public Optional<PlatoConPropietario> obtenerPlatoConPropietarioPorId(Long platoId) {
        return platoJpaRepository.obtenerPlatoConPropietarioById(platoId)
                .map(PlatoConPropietarioProjection::convertirADominio);
    }

    @Override
    public void actualizarPlato(PlatoConPropietario plato) {
        try {
            PlatoEntity platoEntity = platoJpaRepository.findById(plato.getId())
                    .orElseThrow(() -> new NoEncontradoException(MensajesEnum.PLATO_NO_ENCONTRADO));

            platoEntity.setDescripcion(plato.getDescripcion());
            platoEntity.setPrecio(plato.getPrecio());
            platoEntity.setActivo(plato.getActivo());

            platoJpaRepository.saveAndFlush(platoEntity);
        } catch (ObjectOptimisticLockingFailureException _) {
            throw new ConflictoException(MensajesEnum.PLATO_YA_FUE_ACTUALIZADO);
        } catch (DataIntegrityViolationException _) {
            throw new ConflictoException(MensajesEnum.PLATO_YA_EXISTE);
        }
    }
}