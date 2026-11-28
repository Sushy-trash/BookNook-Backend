package backend_BookNook.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import backend_BookNook.demo.model.Categoria;

public interface CategoriaRepository
        extends MongoRepository<Categoria, String> {
}
