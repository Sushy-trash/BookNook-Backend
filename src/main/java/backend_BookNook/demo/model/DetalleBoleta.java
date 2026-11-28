package backend_BookNook.demo.model;

import lombok.Data;

@Data
public class DetalleBoleta {

    private String productoId;
    private String nombreProducto;
    private int cantidad;
    private double precioUnitario;
    private double subtotal;
}
