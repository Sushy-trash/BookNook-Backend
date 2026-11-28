
package backend_BookNook.demo.dto;

public record AuthResponse(
        String token,
        String tipo,
        String id,
        String nombre,
        String correo,
        String rol
) {
}
