package cl.tienda.pasteleria;

import cl.tienda.pasteleria.model.Producto;
import cl.tienda.pasteleria.repository.BoletaRepository;
import cl.tienda.pasteleria.repository.ProductoRepository;
import cl.tienda.pasteleria.repository.UsuarioRepository;
import cl.tienda.pasteleria.service.BoletaService;
import cl.tienda.pasteleria.dto.BoletaRequest;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@ActiveProfiles("test")
class BoletaServiceTest {

    @Autowired
    BoletaService boletaService;

    @Autowired
    ProductoRepository productoRepository;

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    BoletaRepository boletaRepository;

    @Test
    void creaBoletaCalculaTotalYDescuentaStock() {
        Producto producto = productoRepository.findAll().get(0); // primer producto de la semilla
        int stockAntes = producto.getStock();

        BoletaRequest request = new BoletaRequest(List.of(
                new BoletaRequest.ItemRequest(producto.getId(), 2)));

        var boleta = boletaService.crearBoleta(usuarioRepository.findByEmail("cliente@gmail.com").orElseThrow(), request.items());

        java.math.BigDecimal precio = producto.getPrecioOferta() != null ? producto.getPrecioOferta() : producto.getPrecio();
        assertEquals(0, boleta.getTotal().compareTo(precio.multiply(new java.math.BigDecimal(2))));
        assertEquals(stockAntes - 2, productoRepository.findById(producto.getId()).orElseThrow().getStock());
    }

    @Test
    void fallaSiNoHayStock() {
        Producto producto = productoRepository.findAll().get(0);
        BoletaRequest request = new BoletaRequest(List.of(
                new BoletaRequest.ItemRequest(producto.getId(), 9999)));

        ResponseStatusException e = assertThrows(ResponseStatusException.class,
                () -> boletaService.crearBoleta(usuarioRepository.findByEmail("cliente@gmail.com").orElseThrow(), request.items()));

        assertEquals(400, e.getStatusCode().value());
        assertTrue(e.getReason().contains("Stock insuficiente"));
    }
}
