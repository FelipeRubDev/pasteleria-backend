package cl.tienda.pasteleria.controller;

import cl.tienda.pasteleria.dto.BoletaRequest;
import cl.tienda.pasteleria.model.Boleta;
import cl.tienda.pasteleria.model.Usuario;
import cl.tienda.pasteleria.repository.UsuarioRepository;
import cl.tienda.pasteleria.service.BoletaService;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/boletas")
public class BoletaController {

    private final BoletaService boletaService;
    private final UsuarioRepository usuarioRepository;

    public BoletaController(BoletaService boletaService, UsuarioRepository usuarioRepository) {
        this.boletaService = boletaService;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping
    public List<Boleta> listar(Authentication authentication) {
        Usuario usuario = usuarioRepository.findByEmail(authentication.getName()).orElseThrow();
        boolean esAdminOVendedor = usuario.getRol().equals("ADMIN") || usuario.getRol().equals("VENDEDOR");
        return boletaService.listarDeUsuario(usuario, esAdminOVendedor);
    }

    @PostMapping
    public Boleta crear(@RequestBody BoletaRequest request, Authentication authentication) {
        Usuario usuario = usuarioRepository.findByEmail(authentication.getName()).orElseThrow();
        return boletaService.crearBoleta(usuario, request.items(), request.direccion(), request.entrega());
    }
}
