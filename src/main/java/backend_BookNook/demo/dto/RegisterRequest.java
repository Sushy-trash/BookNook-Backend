package backend_BookNook.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(

    @NotBlank
    @Size(max = 50)
    String nombre,

    @NotBlank
    @Size(max = 100)
    String apellido,

    @NotBlank
    @Email
    String correo,

    @NotBlank
    @Size(max = 20)
    String telefono,

    @NotBlank
    @Size(max = 300)
    String direccion,

    @NotBlank
    @Size(min = 8, max = 10)
    String password

) {}