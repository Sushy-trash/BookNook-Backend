package backend_BookNook.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import backend_BookNook.demo.model.Producto;
import backend_BookNook.demo.repository.ProductoRepository;

@Service
public class ProductoService {

    private final ProductoRepository repository;

    public ProductoService(ProductoRepository repository) {
        this.repository = repository;
    }

    public List<Producto> listar() {
        return repository.findAll();
    }

    public Producto buscarPorId(String id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Producto no encontrado"));
    }

    public Producto guardar(Producto producto) {
        return repository.save(producto);
    }

    public Producto actualizar(String id, Producto producto) {
        Producto existente = buscarPorId(id);

        existente.setNombre(producto.getNombre());
        existente.setDescripcion(producto.getDescripcion());
        existente.setPrecio(producto.getPrecio());
        existente.setStock(producto.getStock());
        existente.setImagen(producto.getImagen());
        existente.setCategoriaId(producto.getCategoriaId());

        return repository.save(existente);
    }

    public void eliminar(String id) {
        Producto existente = buscarPorId(id);
        repository.delete(existente);
    }
}
