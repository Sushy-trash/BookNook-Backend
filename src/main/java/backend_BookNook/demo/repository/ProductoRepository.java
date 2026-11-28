
package backend_BookNook.demo.repository;

import org.springframework.data.mongodb.repository.MongoRepository;
import backend_BookNook.demo.model.Producto;

public interface ProductoRepository extends MongoRepository<Producto, String> {

    boolean existsByCategoriaId(String categoriaId);

}
