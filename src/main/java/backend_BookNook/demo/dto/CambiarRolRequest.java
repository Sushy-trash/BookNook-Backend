package backend_BookNook.demo.dto;

import backend_BookNook.demo.enums.Rol;
import jakarta.validation.constraints.NotNull;

public record CambiarRolRequest(
    @NotNull Rol rol
) {}