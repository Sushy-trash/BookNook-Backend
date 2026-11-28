package backend_BookNook.demo.repository;

import java.util.Optional;

import org.springframework.data.mongodb.repository.MongoRepository;
import backend_BookNook.demo.model.Usuario;

public interface UsuarioRepository
        extends MongoRepository<Usuario, String> {

    Optional<Usuario> findByCorreo(String correo);
}