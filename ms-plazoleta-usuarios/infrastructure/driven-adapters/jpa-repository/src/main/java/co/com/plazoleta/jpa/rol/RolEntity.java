package co.com.plazoleta.jpa.rol;

import co.com.plazoleta.model.rol.Rol;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "roles")
@Entity
public class RolEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String nombre;

    public RolEntity(Rol rol) {
        this.id = rol.getId();
        this.nombre = rol.getNombre();
    }

    public Rol convertirADominio() {
        return new Rol(this.id, this.nombre);
    }
}
