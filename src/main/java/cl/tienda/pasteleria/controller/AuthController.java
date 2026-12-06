package cl.tienda.pasteleria.controller;

import cl.tienda.pasteleria.model.Usuario;
import cl.tienda.pasteleria.repository.UsuarioRepository;
import cl.tienda.pasteleria.security.JwtUtil;
import cl.tienda.pasteleria.dto.LoginRequest;
import cl.tienda.pasteleria.dto.LoginResponse;
import cl.tienda.pasteleria.dto.UsuarioRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<?> registro(@Valid @RequestBody UsuarioRequest request) {
        if (usuarioRepository.findByEmail(request.email()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Este correo ya está registrado");
        }
        if (usuarioRepository.findByRun(request.run()).isPresent()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Este RUN ya está registrado");
        }
        String error = validarDatos(request);
        if (error != null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
        }

        Usuario usuario = new Usuario();
        usuario.setEmail(request.email());
        usuario.setPassword(passwordEncoder.encode(request.password()));
        usuario.setRol("CLIENTE");
        aplicarDatos(usuario, request);
        usuarioRepository.save(usuario);

        return ResponseEntity.ok(respuesta(usuario));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@Valid @RequestBody LoginRequest request) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.email(), request.password()));
            Usuario usuario = usuarioRepository.findByEmail(request.email()).orElseThrow();
            return ResponseEntity.ok(respuesta(usuario));
        } catch (AuthenticationException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Email o clave incorrecta");
        }
    }

    @GetMapping("/me")
    public Usuario me(Authentication authentication) {
        return usuarioRepository.findByEmail(authentication.getName()).orElseThrow();
    }

    @PostMapping("/renovar")
    public LoginResponse renovar(Authentication authentication) {
        Usuario usuario = usuarioRepository.findByEmail(authentication.getName()).orElseThrow();
        return respuesta(usuario);
    }

    private LoginResponse respuesta(Usuario usuario) {
        String token = jwtUtil.generarToken(usuario.getEmail(), usuario.getRol());
        return new LoginResponse(token, usuario.getEmail(), usuario.getNombre(), usuario.getRol());
    }

    private String validarDatos(UsuarioRequest request) {
        if (!Usuario.runValido(request.run())) {
            return "El RUN no es válido";
        }
        if (request.password() == null || request.password().length() < 4 || request.password().length() > 10) {
            return "La contraseña debe tener entre 4 y 10 caracteres";
        }
        return null;
    }

    private void aplicarDatos(Usuario usuario, UsuarioRequest request) {
        usuario.setRun(request.run());
        usuario.setNombre(request.nombre());
        usuario.setApellidos(request.apellidos());
        usuario.setFechaNacimiento(request.fechaNacimiento());
        usuario.setRegion(request.region());
        usuario.setComuna(request.comuna());
        usuario.setDireccion(request.direccion());
    }
}
