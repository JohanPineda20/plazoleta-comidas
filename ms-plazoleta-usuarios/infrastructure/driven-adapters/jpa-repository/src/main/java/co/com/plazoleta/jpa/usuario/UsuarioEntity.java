package co.com.plazoleta.jpa.usuario;

import co.com.plazoleta.jpa.rol.RolEntity;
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
@Table(name = "usuarios")
@Entity
public class UsuarioEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 50)
    private String nombre;

    @Column(nullable = false, length = 50)
    private String apellido;

    @Column(nullable = false, unique = true, length = 15)
    private String documentoIdentidad;

    @Column(nullable = false, length = 13)
    private String celular;

    @Column(nullable = false)
    private LocalDate fechaNacimiento;

    @Column(nullable = false, unique = true, length = 100)
    private String correo;

    @Column(nullable = false)
    private String clave;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(nullable = false, updatable = false)
    private RolEntity rol;

    public UsuarioEntity(Usuario usuario, String claveCodificada) {
        this.nombre = usuario.getNombre();
        this.apellido = usuario.getApellido();
        this.documentoIdentidad = usuario.getDocumentoIdentidad();
        this.celular = usuario.getCelular();
        this.fechaNacimiento = usuario.getFechaNacimiento();
        this.correo = usuario.getCorreo();
        this.clave = claveCodificada;
        this.rol = new RolEntity(usuario.getRol());
    }

    public Usuario convertirADominio() {
        return Usuario.builder()
                .id(this.id)
                .nombre(this.nombre)
                .apellido(this.apellido)
                .documentoIdentidad(this.documentoIdentidad)
                .celular(this.celular)
                .fechaNacimiento(this.fechaNacimiento)
                .correo(this.correo)
                .rol(this.rol.convertirADominio())
                .build();
    }
}
