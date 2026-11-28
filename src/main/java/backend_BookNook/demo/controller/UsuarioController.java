
package backend_BookNook.demo.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import backend_BookNook.demo.dto.CambiarRolRequest;
import backend_BookNook.demo.dto.UsuarioResponse;
import backend_BookNook.demo.service.UsuarioService;

@RestController
@RequestMapping("/api/v1/usuarios")
@PreAuthorize("hasRole('ADMINISTRADOR')")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    @GetMapping
    public List<UsuarioResponse> listar() {
        return service.listar();
    }

    @PutMapping("/{id}/rol")
    public UsuarioResponse cambiarRol(
            @PathVariable String id,
            @Valid @RequestBody CambiarRolRequest request,
            @AuthenticationPrincipal Jwt jwt) {

        String idAdministrador = jwt.getClaimAsString("id");

        return service.cambiarRol(
                id,
                request,
                idAdministrador
        );
    }
}
