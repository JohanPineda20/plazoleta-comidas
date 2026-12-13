package co.com.plazoleta.api.security;

import co.com.plazoleta.model.enums.RolEnum;
import co.com.plazoleta.model.usuario.UsuarioAutenticado;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Base64;

@Service
public class JwtService {

    private final SecretKey claveSecreta;

    public JwtService(@Value("${jwt.secret-key}") String claveSecreta) {
        byte[] keyBytes = Base64.getDecoder().decode(claveSecreta);
        this.claveSecreta = Keys.hmacShaKeyFor(keyBytes);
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

        return new UsuarioAutenticado(id, correo, RolEnum.buscarPorNombre(rol), token);
    }

    private Claims extraerClaims(String token) {
        return Jwts.parser()
                .verifyWith(claveSecreta)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }
}