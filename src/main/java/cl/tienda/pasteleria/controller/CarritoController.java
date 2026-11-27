package cl.tienda.pasteleria.controller;

import cl.tienda.pasteleria.dto.CarritoRequest;
import cl.tienda.pasteleria.model.Carrito;
import cl.tienda.pasteleria.service.CarritoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/carrito")
public class CarritoController {

    private final CarritoService carritoService;

    public CarritoController(CarritoService carritoService) {
        this.carritoService = carritoService;
    }

    @GetMapping
    public List<Carrito> listar() {
        return carritoService.listar();
    }

    @PostMapping
    public Carrito agregar(@RequestBody CarritoRequest request) {
        return carritoService.agregar(request.productoId(), request.cantidad());
    }

    @PutMapping("/{productoId}")
    public Carrito actualizar(@PathVariable Long productoId, @RequestBody CarritoRequest request) {
        return carritoService.actualizar(productoId, request.cantidad());
    }

    @DeleteMapping("/{productoId}")
    public void eliminar(@PathVariable Long productoId) {
        carritoService.eliminar(productoId);
    }

    @DeleteMapping
    public void vaciar() {
        carritoService.vaciar();
    }
}
