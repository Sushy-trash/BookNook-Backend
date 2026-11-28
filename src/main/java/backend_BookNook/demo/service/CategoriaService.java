
package backend_BookNook.demo.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import backend_BookNook.demo.model.Categoria;
import backend_BookNook.demo.repository.CategoriaRepository;
import backend_BookNook.demo.repository.ProductoRepository;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;
    private final ProductoRepository productoRepository;

    public CategoriaService(
            CategoriaRepository repository,
            ProductoRepository productoRepository) {
        this.repository = repository;
        this.productoRepository = productoRepository;
    }

    public List<Categoria> listar() {
        return repository.findAll();
    }

    public Categoria guardar(Categoria categoria) {
        return repository.save(categoria);
    }

    public Categoria buscarPorId(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Categoría no encontrada"
                ));
    }

    public Categoria actualizar(String id, Categoria categoria) {
        Categoria existente = buscarPorId(id);

        existente.setNombre(categoria.getNombre());
        existente.setDescripcion(categoria.getDescripcion());

        return repository.save(existente);
    }

    public void eliminar(String id) {

        Categoria existente = buscarPorId(id);

        if (productoRepository.existsByCategoriaId(id)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "No se puede eliminar una categoría que tiene productos asociados"
            );
        }

        repository.delete(existente);
    }
}
