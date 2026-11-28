package backend_BookNook.demo.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import backend_BookNook.demo.dto.CrearBoletaRequest;
import backend_BookNook.demo.model.Boleta;
import backend_BookNook.demo.service.BoletaService;

@RestController
@RequestMapping("/api/v1/boletas")
public class BoletaController {

    private final BoletaService service;

    public BoletaController(BoletaService service) {
        this.service = service;
    }

    @PostMapping
    @PreAuthorize("hasRole('CLIENTE')")
    public Boleta crear(
            @Valid @RequestBody CrearBoletaRequest request,
            Authentication authentication) {

        return service.crear(authentication.getName(), request);
    }

    @GetMapping
    @PreAuthorize("hasAnyRole('ADMINISTRADOR','VENDEDOR')")
    public List<Boleta> listarTodas() {
        return service.listarTodas();
    }

    @GetMapping("/mis-compras")
    @PreAuthorize("hasRole('CLIENTE')")
    public List<Boleta> misCompras(Authentication authentication) {
        return service.listarPorUsuario(authentication.getName());
    }

    @GetMapping("/{id}")
    public Boleta buscar(
            @PathVariable String id,
            Authentication authentication) {

        boolean puedeVerTodas = authentication.getAuthorities()
            .stream()
            .anyMatch(a ->
                a.getAuthority().equals("ROLE_ADMINISTRADOR")
                || a.getAuthority().equals("ROLE_VENDEDOR")
            );

        return service.buscarPorId(
            id,
            authentication.getName(),
            puedeVerTodas
        );
    }
}