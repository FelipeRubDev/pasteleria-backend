package cl.tienda.pasteleria.controller;

import cl.tienda.pasteleria.model.Mensaje;
import cl.tienda.pasteleria.repository.MensajeRepository;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/mensajes")
public class MensajeController {

    private final MensajeRepository mensajeRepository;

    public MensajeController(MensajeRepository mensajeRepository) {
        this.mensajeRepository = mensajeRepository;
    }

    @GetMapping
    public List<Mensaje> listar() {
        return mensajeRepository.findAll();
    }

    @PostMapping
    public Mensaje crear(@Valid @RequestBody Mensaje mensaje) {
        mensaje.setId(null);
        mensaje.setFecha(LocalDateTime.now());
        return mensajeRepository.save(mensaje);
    }
}
