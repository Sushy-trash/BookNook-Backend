package backend_BookNook.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import backend_BookNook.demo.model.Categoria;
import backend_BookNook.demo.repository.CategoriaRepository;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;

    public CategoriaService(CategoriaRepository repository) {
        this.repository = repository;
    }

    public List<Categoria> listar() {
        return repository.findAll();
    }

    public Categoria guardar(Categoria categoria) {
        return repository.save(categoria);
    }

    public Categoria buscarPorId(String id) {
        return repository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Categoría no encontrada"));
    }

    public Categoria actualizar(String id, Categoria categoria) {
        Categoria existente = buscarPorId(id);

        existente.setNombre(categoria.getNombre());
        existente.setDescripcion(categoria.getDescripcion());

        return repository.save(existente);
    }

    public void eliminar(String id) {
        Categoria existente = buscarPorId(id);
        repository.delete(existente);
    }
}
