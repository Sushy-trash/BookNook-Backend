
package backend_BookNook.demo.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import backend_BookNook.demo.dto.CambiarRolRequest;
import backend_BookNook.demo.dto.UsuarioResponse;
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
                .map(this::convertirRespuesta)
                .toList();
    }

    public UsuarioResponse cambiarRol(
            String id,
            CambiarRolRequest request,
            String idAdministrador) {

        if (id.equals(idAdministrador)) {
            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "No puedes modificar tu propio rol"
            );
        }

        Usuario usuario = repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Usuario no encontrado"
                ));

        usuario.setRol(request.rol());

        Usuario actualizado = repository.save(usuario);

        return convertirRespuesta(actualizado);
    }

    private UsuarioResponse convertirRespuesta(Usuario usuario) {
        return new UsuarioResponse(
                usuario.getId(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getCorreo(),
                usuario.getTelefono(),
                usuario.getDireccion(),
                usuario.getRol().name()
        );
    }
}
