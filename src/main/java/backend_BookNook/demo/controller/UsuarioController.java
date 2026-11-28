package backend_BookNook.demo.controller;

import java.util.List;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import backend_BookNook.demo.dto.*;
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

    @GetMapping("/{id}")
    public UsuarioResponse buscar(@PathVariable String id) {
        return service.buscarPorId(id);
    }

    @PutMapping("/{id}/rol")
    public UsuarioResponse cambiarRol(
            @PathVariable String id,
            @RequestBody CambiarRolRequest request) {

        return service.cambiarRol(id, request.rol());
    }
}