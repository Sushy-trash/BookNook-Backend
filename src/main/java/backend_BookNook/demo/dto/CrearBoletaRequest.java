package backend_BookNook.demo.dto;

import java.util.List;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;

public record CrearBoletaRequest(
    @NotEmpty List<@Valid ItemBoletaRequest> detalles
) {}