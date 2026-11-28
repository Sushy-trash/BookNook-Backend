
package backend_BookNook.demo.security;

import backend_BookNook.demo.model.Usuario;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.util.Base64;
import java.util.LinkedHashMap;
import java.util.Map;

@Service
public class JwtService {

    private final String secret;
    private final ObjectMapper objectMapper;

    public JwtService(@Value("${app.jwt.secret}") String secret) {
        this.secret = secret;
        this.objectMapper = new ObjectMapper();

        if (secret.getBytes(StandardCharsets.UTF_8).length < 32) {
            throw new IllegalArgumentException(
                    "El secreto JWT debe tener al menos 32 bytes"
            );
        }
    }

    public String generarToken(Usuario usuario) {
        try {
            Base64.Encoder encoder =
                    Base64.getUrlEncoder().withoutPadding();

            String header = encoder.encodeToString(
                    objectMapper.writeValueAsBytes(
                            Map.of("alg", "HS256", "typ", "JWT")
                    )
            );

            Instant ahora = Instant.now();

            Map<String, Object> claims = new LinkedHashMap<>();
            claims.put("sub", usuario.getCorreo());
            claims.put("id", usuario.getId());
            claims.put("nombre", usuario.getNombre());
            claims.put("correo", usuario.getCorreo());
            claims.put("rol", usuario.getRol().name());
            claims.put("iat", ahora.getEpochSecond());
            claims.put("exp", ahora.plusSeconds(86400).getEpochSecond());

            String payload = encoder.encodeToString(
                    objectMapper.writeValueAsBytes(claims)
            );

            String contenido = header + "." + payload;
            String firma = encoder.encodeToString(firmar(contenido));

            return contenido + "." + firma;

        } catch (JsonProcessingException e) {
            throw new IllegalStateException(
                    "Error al generar JWT", e
            );
        }
    }

    private byte[] firmar(String contenido) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");

            SecretKeySpec key = new SecretKeySpec(
                    secret.getBytes(StandardCharsets.UTF_8),
                    "HmacSHA256"
            );

            mac.init(key);

            return mac.doFinal(
                    contenido.getBytes(StandardCharsets.UTF_8)
            );

        } catch (Exception e) {
            throw new IllegalStateException(
                    "Error al firmar JWT", e
            );
        }
    }
}
