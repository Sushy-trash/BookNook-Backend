package backend_BookNook.demo.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import backend_BookNook.demo.dto.UsuarioResponse;
import backend_BookNook.demo.enums.Rol;
import backend_BookNook.demo.model.Usuario;
import backend_BookNook.demo.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;

    public UsuarioService(UsuarioRepository repository) {
        this.repository = repository;
    }

    public List<UsuarioResponse> listar() {
        return repository.findAll()
            .stream()
            .map(this::convertir)
            .toList();
    }

    public UsuarioResponse buscarPorId(String id) {

        Usuario usuario = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Usuario no encontrado"
            ));

        return convertir(usuario);
    }

    public UsuarioResponse cambiarRol(String id, Rol rol) {

        Usuario usuario = repository.findById(id)
            .orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Usuario no encontrado"
            ));

        usuario.setRol(rol);

        return convertir(repository.save(usuario));
    }

    private UsuarioResponse convertir(Usuario usuario) {
        return new UsuarioResponse(
            usuario.getId(),
            usuario.getNombre(),
            usuario.getCorreo(),
            usuario.getRol()
        );
    }
}