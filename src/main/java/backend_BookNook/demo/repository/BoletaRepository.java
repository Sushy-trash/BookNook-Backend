package backend_BookNook.demo.repository;

import java.util.List;

import org.springframework.data.mongodb.repository.MongoRepository;
import backend_BookNook.demo.model.Boleta;

public interface BoletaRepository
        extends MongoRepository<Boleta, String> {

    List<Boleta> findByUsuarioId(String usuarioId);
}
