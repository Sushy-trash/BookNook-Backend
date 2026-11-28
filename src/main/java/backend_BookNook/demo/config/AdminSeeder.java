package backend_BookNook.demo.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import backend_BookNook.demo.enums.Rol;
import backend_BookNook.demo.model.Usuario;
import backend_BookNook.demo.repository.UsuarioRepository;

@Component
public class AdminSeeder implements CommandLineRunner {

    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;

    @Value("${app.admin.email:}")
    private String email;

    @Value("${app.admin.password:}")
    private String password;

    public AdminSeeder(
            UsuarioRepository repository,
            PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    @Override
    public void run(String... args) {

        if (email.isBlank() || password.isBlank()) {
            return;
        }

        if (repository.findByCorreo(email).isEmpty()) {

            Usuario admin = new Usuario();

            admin.setNombre("Administrador BookNook");
            admin.setCorreo(email);
            admin.setPassword(encoder.encode(password));
            admin.setRol(Rol.ADMINISTRADOR);

            repository.save(admin);
        }
    }
}