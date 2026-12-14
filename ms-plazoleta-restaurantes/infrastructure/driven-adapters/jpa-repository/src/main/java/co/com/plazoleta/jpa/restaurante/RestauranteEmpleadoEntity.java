package co.com.plazoleta.jpa.restaurante;

import co.com.plazoleta.model.restaurante.Restaurante;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "restaurante_empleados")
@Entity
public class RestauranteEmpleadoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, updatable = false)
    private Long empleadoId;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false, updatable = false)
    private RestauranteEntity restaurante;

    public RestauranteEmpleadoEntity(Long empleadoId, RestauranteEntity restauranteEntity) {
        this.empleadoId = empleadoId;
        this.restaurante = restauranteEntity;
    }
}