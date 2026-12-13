package co.com.plazoleta.api.security;

import co.com.plazoleta.model.enums.MensajesEnum;
import co.com.plazoleta.model.excepciones.AutenticacionException;
import co.com.plazoleta.model.rol.RolEnum;
import co.com.plazoleta.model.usuario.Usuario;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.time.Instant;
import java.util.Base64;
import java.util.Date;
import java.util.Map;

@Service
public class JwtService {

    private final SecretKey claveSecreta;
    private final Duration tiempoExpiracion;

    public JwtService(
            @Value("${jwt.secret-key}") String claveSecreta,
            @Value("${jwt.expiration-time}") Duration tiempoExpiracion) {
        byte[] keyBytes = Base64.getDecoder().decode(claveSecreta);
        this.claveSecreta = Keys.hmacShaKeyFor(keyBytes);
        this.tiempoExpiracion = tiempoExpiracion;
    }

    public String generarToken(Usuario usuario) {
        Instant ahora = Instant.now();
        return Jwts.builder()
                .subject(usuario.getCorreo())
                .claims(Map.of("id", usuario.getId(), "rol", usuario.getRol().getNombre()))
                .issuedAt(Date.from(ahora))
                .expiration(Date.from(ahora.plus(tiempoExpiracion)))
                .signWith(claveSecreta, Jwts.SIG.HS256)
                .compact();
    }

    public boolean esTokenValido(String token) {
        try {
            extraerClaims(token);
            return true;
        } catch (JwtException | IllegalArgumentException _) {
            return false;
        }
    }

    public UsuarioAutenticado extraerUsuarioAutenticado(String token) {
        Claims claims = extraerClaims(token);

        Long id = claims.get("id", Long.class);
        String correo = claims.getSubject();
        String rol = claims.get("rol", String.class);

        return new UsuarioAutenticado(id, correo, RolEnum.buscarPorNombre(rol));
    }

    private Claims extraerClaims(String token) {
        return Jwts.parser()
                .verifyWith(claveSecreta)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}