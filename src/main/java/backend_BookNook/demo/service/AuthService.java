package backend_BookNook.demo.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import backend_BookNook.demo.dto.*;
import backend_BookNook.demo.enums.Rol;
import backend_BookNook.demo.model.Usuario;
import backend_BookNook.demo.repository.UsuarioRepository;
import backend_BookNook.demo.security.JwtService;

@Service
public class AuthService {

    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public AuthService(
            UsuarioRepository repository,
            PasswordEncoder encoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.repository = repository;
        this.encoder = encoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    public AuthResponse registrar(RegisterRequest request) {

        String correo = request.correo().trim().toLowerCase();

        if (repository.findByCorreo(correo).isPresent()) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "El correo ya está registrado"
            );
        }

        Usuario usuario = new Usuario();

        usuario.setNombre(request.nombre().trim());
        usuario.setApellido(request.apellido().trim());
        usuario.setCorreo(correo);
        usuario.setTelefono(request.telefono().trim());
        usuario.setDireccion(request.direccion().trim());
        usuario.setPassword(encoder.encode(request.password()));

        // El registro público siempre crea clientes.
        usuario.setRol(Rol.CLIENTE);

        usuario = repository.save(usuario);

        return generarRespuesta(usuario);
    }

    public AuthResponse login(LoginRequest request) {

        String correo = request.correo().trim().toLowerCase();

        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                correo,
                request.password()
            )
        );

        Usuario usuario = repository.findByCorreo(correo)
            .orElseThrow(() ->
                new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "Credenciales incorrectas"
                )
            );

        return generarRespuesta(usuario);
    }

    private AuthResponse generarRespuesta(Usuario usuario) {

        String token = jwtService.generarToken(usuario);

        return new AuthResponse(
            token,
            "Bearer",
            usuario.getId(),
            usuario.getNombre(),
            usuario.getCorreo(),
            usuario.getRol().name()
        );
    }
}