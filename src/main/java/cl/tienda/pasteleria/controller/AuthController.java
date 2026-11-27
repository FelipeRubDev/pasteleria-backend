package cl.tienda.pasteleria.controller;

import cl.tienda.pasteleria.model.Usuario;
import cl.tienda.pasteleria.repository.UsuarioRepository;
import cl.tienda.pasteleria.security.JwtUtil;
import cl.tienda.pasteleria.dto.LoginRequest;
import cl.tienda.pasteleria.dto.LoginResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthController(AuthenticationManager authenticationManager, JwtUtil jwtUtil,
                          UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/registro")
    public ResponseEntity<?> registro(@RequestBody LoginRequest request) {
        if (usuarioRepository.findByEmail(request.email()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Este correo ya está registrado");
        }
        Usuario usuario = new Usuario();
        usuario.setEmail(request.email());
        usuario.setPassword(passwordEncoder.encode(request.password()));
        usuario.setNombre(request.nombre() == null ? "Cliente" : request.nombre());
        usuario.setRol("CLIENTE");
        usuarioRepository.save(usuario);
        String token = jwtUtil.generarToken(usuario.getEmail(), usuario.getRol());
        return ResponseEntity.ok(new LoginResponse(token, usuario.getEmail(),
                usuario.getNombre(), usuario.getRol()));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request) {
        try {
            Authentication auth = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.email(), request.password()));
            Usuario usuario = usuarioRepository.findByEmail(request.email()).orElseThrow();
            String token = jwtUtil.generarToken(usuario.getEmail(), usuario.getRol());
            return ResponseEntity.ok(new LoginResponse(token, usuario.getEmail(),
                    usuario.getNombre(), usuario.getRol()));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email o clave incorrecta");
        }
    }
}
