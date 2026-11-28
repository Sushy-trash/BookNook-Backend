package backend_BookNook.demo.model;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Data;

@Data
@Document(collection = "boletas")
public class Boleta {

    @Id
    private String id;

    private String usuarioId;
    private LocalDateTime fecha;
    private List<DetalleBoleta> detalles;
    private double total;
}
