package backend_BookNook.demo.security;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import backend_BookNook.demo.model.Usuario;
import backend_BookNook.demo.repository.UsuarioRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository repository;

    public CustomUserDetailsService(UsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String correo) {
        Usuario usuario = repository.findByCorreo(correo)
            .orElseThrow(() ->
                new UsernameNotFoundException("Usuario no encontrado"));

        return User.withUsername(usuario.getCorreo())
            .password(usuario.getPassword())
            .authorities("ROLE_" + usuario.getRol().name())
            .build();
    }
}