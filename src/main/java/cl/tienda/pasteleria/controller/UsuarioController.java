package cl.tienda.pasteleria.controller;

import cl.tienda.pasteleria.dto.UsuarioRequest;
import cl.tienda.pasteleria.model.Usuario;
import cl.tienda.pasteleria.repository.UsuarioRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/v1/usuarios")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @GetMapping
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    @GetMapping("/{id}")
    public Usuario obtener(@PathVariable Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuario no encontrado"));
    }

    @PostMapping
    public Usuario crear(@Valid @RequestBody UsuarioRequest datos) {
        validar(datos, null);
        Usuario usuario = new Usuario();
        usuario.setEmail(datos.email());
        usuario.setPassword(passwordEncoder.encode(datos.password()));
        usuario.setRol(datos.rol() == null || datos.rol().isBlank() ? "CLIENTE" : datos.rol());
        aplicarDatos(usuario, datos);
        return usuarioRepository.save(usuario);
    }

    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable Long id, @Valid @RequestBody UsuarioRequest datos) {
        Usuario usuario = obtener(id);
        validar(datos, id);
        usuario.setEmail(datos.email());
        if (datos.password() != null && !datos.password().isBlank()) {
            if (datos.password().length() < 4 || datos.password().length() > 10) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "La contraseña debe tener entre 4 y 10 caracteres");
            }
            usuario.setPassword(passwordEncoder.encode(datos.password()));
        }
        if (datos.rol() != null && !datos.rol().isBlank()) {
            usuario.setRol(datos.rol());
        }
        aplicarDatos(usuario, datos);
        return usuarioRepository.save(usuario);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        usuarioRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private void validar(UsuarioRequest datos, Long idActual) {
        if (!Usuario.runValido(datos.run())) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El RUN no es válido");
        }
        if (datos.password() != null && !datos.password().isBlank()
                && (datos.password().length() < 4 || datos.password().length() > 10)) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La contraseña debe tener entre 4 y 10 caracteres");
        }
        if (datos.password() == null || datos.password().isBlank()) {
            if (idActual == null) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña es obligatoria");
            }
        }
        usuarioRepository.findByEmail(datos.email()).ifPresent(otro -> {
            if (!otro.getId().equals(idActual)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Este correo ya está registrado");
            }
        });
        usuarioRepository.findByRun(datos.run()).ifPresent(otro -> {
            if (!otro.getId().equals(idActual)) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Este RUN ya está registrado");
            }
        });
        if (datos.rol() != null && !datos.rol().isBlank()
                && !datos.rol().equals("ADMIN") && !datos.rol().equals("VENDEDOR")
                && !datos.rol().equals("CLIENTE")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Rol no válido");
        }
    }

    private void aplicarDatos(Usuario usuario, UsuarioRequest datos) {
        usuario.setRun(datos.run());
        usuario.setNombre(datos.nombre());
        usuario.setApellidos(datos.apellidos());
        usuario.setFechaNacimiento(datos.fechaNacimiento());
        usuario.setRegion(datos.region());
        usuario.setComuna(datos.comuna());
        usuario.setDireccion(datos.direccion());
    }
}
