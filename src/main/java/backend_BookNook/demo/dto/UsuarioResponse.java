package backend_BookNook.demo.dto;

import backend_BookNook.demo.enums.Rol;

public record UsuarioResponse(
    String id,
    String nombre,
    String correo,
    Rol rol
) {}