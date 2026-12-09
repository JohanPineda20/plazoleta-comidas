package co.com.plazoleta.jpa.restaurante;

import co.com.plazoleta.model.restaurante.Restaurante;
import co.com.plazoleta.model.usuario.Usuario;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "restaurantes")
@Entity
public class RestauranteEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 100)
    private String nombre;

    @Column(nullable = false, unique = true, length = 10)
    private String nit;

    @Column(nullable = false, length = 100)
    private String direccion;

    @Column(nullable = false, length = 13)
    private String telefono;

    @Column(nullable = false)
    private String urlLogo;

    @Column(nullable = false, unique = true, updatable = false)
    Long propietarioId;

    public RestauranteEntity(Restaurante restaurante) {
        this.nombre = restaurante.getNombre();
        this.nit = restaurante.getNit();
        this.direccion = restaurante.getDireccion();
        this.telefono = restaurante.getTelefono();
        this.urlLogo = restaurante.getUrlLogo();
        this.propietarioId = restaurante.getPropietario().getId();
    }

    public Restaurante convertirADominio(Usuario propietario) {
        return Restaurante.builder()
                .id(id)
                .nombre(nombre)
                .nit(nit)
                .direccion(direccion)
                .telefono(telefono)
                .urlLogo(urlLogo)
                .propietario(propietario)
                .build();
    }
}