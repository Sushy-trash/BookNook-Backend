
package backend_BookNook.demo.dto;

public record UsuarioResponse(
        String id,
        String nombre,
        String apellido,
        String correo,
        String telefono,
        String direccion,
        String rol
) {
}
