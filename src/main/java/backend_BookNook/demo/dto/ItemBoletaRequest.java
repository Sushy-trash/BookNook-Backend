package backend_BookNook.demo.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record ItemBoletaRequest(
    @NotBlank String productoId,
    @Min(1) int cantidad
) {}