package backend_BookNook.demo.service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import backend_BookNook.demo.dto.*;
import backend_BookNook.demo.model.*;
import backend_BookNook.demo.repository.*;

@Service
public class BoletaService {

    private final BoletaRepository boletaRepository;
    private final ProductoRepository productoRepository;
    private final UsuarioRepository usuarioRepository;

    public BoletaService(
            BoletaRepository boletaRepository,
            ProductoRepository productoRepository,
            UsuarioRepository usuarioRepository) {

        this.boletaRepository = boletaRepository;
        this.productoRepository = productoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    public Boleta crear(String correo, CrearBoletaRequest request) {

        Usuario usuario = usuarioRepository.findByCorreo(correo)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Usuario no encontrado"
            ));

        List<DetalleBoleta> detalles = new ArrayList<>();
        double total = 0;

        for (ItemBoletaRequest item : request.detalles()) {

            Producto producto = productoRepository.findById(
                item.productoId()
            ).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Producto no encontrado"
            ));

            if (item.cantidad() <= 0) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST, "Cantidad inválida"
                );
            }

            if (producto.getStock() < item.cantidad()) {
                throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Stock insuficiente para: " + producto.getNombre()
                );
            }

            DetalleBoleta detalle = new DetalleBoleta();

            detalle.setProductoId(producto.getId());
            detalle.setNombreProducto(producto.getNombre());
            detalle.setCantidad(item.cantidad());
            detalle.setPrecioUnitario(producto.getPrecio());

            double subtotal = producto.getPrecio() * item.cantidad();

            detalle.setSubtotal(subtotal);

            detalles.add(detalle);
            total += subtotal;

            producto.setStock(producto.getStock() - item.cantidad());
            productoRepository.save(producto);
        }

        Boleta boleta = new Boleta();

        boleta.setUsuarioId(usuario.getId());
        boleta.setFecha(LocalDateTime.now());
        boleta.setDetalles(detalles);
        boleta.setTotal(total);

        return boletaRepository.save(boleta);
    }

    public List<Boleta> listarTodas() {
        return boletaRepository.findAll();
    }

    public List<Boleta> listarPorUsuario(String correo) {

        Usuario usuario = usuarioRepository.findByCorreo(correo)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Usuario no encontrado"
            ));

        return boletaRepository.findByUsuarioId(usuario.getId());
    }

    public Boleta buscarPorId(String id, String correo, boolean puedeVerTodas) {

        Boleta boleta = boletaRepository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Boleta no encontrada"
            ));

        if (!puedeVerTodas) {

            Usuario usuario = usuarioRepository.findByCorreo(correo)
                .orElseThrow(() -> new ResponseStatusException(
                    HttpStatus.NOT_FOUND, "Usuario no encontrado"
                ));

            if (!boleta.getUsuarioId().equals(usuario.getId())) {
                throw new ResponseStatusException(
                    HttpStatus.FORBIDDEN, "No puedes consultar esta boleta"
                );
            }
        }

        return boleta;
    }
}