package backend_BookNook.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(
    @NotBlank String nombre,
    @NotBlank @Email String correo,
    @NotBlank @Size(min = 8) String password
) {}