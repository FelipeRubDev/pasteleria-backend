package cl.tienda.pasteleria;

import cl.tienda.pasteleria.model.Carrito;
import cl.tienda.pasteleria.model.Producto;
import cl.tienda.pasteleria.repository.CarritoRepository;
import cl.tienda.pasteleria.repository.ProductoRepository;
import cl.tienda.pasteleria.service.CarritoService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.server.ResponseStatusException;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class CarritoServiceTest {

    @Autowired
    CarritoService carritoService;

    @Autowired
    CarritoRepository carritoRepository;

    @Autowired
    ProductoRepository productoRepository;

    Long productoId;

    @BeforeEach
    void preparar() {
        carritoRepository.deleteAll();
        productoId = productoRepository.findAll().get(0).getId();
    }

    @Test
    void agregarElMismoProductoSumaLaCantidad() {
        carritoService.agregar(productoId, 2);
        Carrito item = carritoService.agregar(productoId, 3);

        assertEquals(5, item.getCantidad());
        assertEquals(1, carritoService.listar().size());
    }

    @Test
    void noSePuedeAgregarMasQueElStock() {
        Producto producto = productoRepository.findById(productoId).orElseThrow();

        ResponseStatusException e = assertThrows(ResponseStatusException.class,
                () -> carritoService.agregar(productoId, producto.getStock() + 1));

        assertEquals(400, e.getStatusCode().value());
        assertTrue(e.getReason().contains("Stock insuficiente"));
    }

    @Test
    void eliminarSacaElProductoDelCarrito() {
        carritoService.agregar(productoId, 1);

        carritoService.eliminar(productoId);

        assertTrue(carritoService.listar().isEmpty());
    }
}
