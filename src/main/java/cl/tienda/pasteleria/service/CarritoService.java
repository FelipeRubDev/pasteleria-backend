package cl.tienda.pasteleria.service;

import cl.tienda.pasteleria.model.Carrito;
import cl.tienda.pasteleria.model.Producto;
import cl.tienda.pasteleria.repository.CarritoRepository;
import cl.tienda.pasteleria.repository.ProductoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CarritoService {

    private final CarritoRepository carritoRepository;
    private final ProductoRepository productoRepository;

    public CarritoService(CarritoRepository carritoRepository, ProductoRepository productoRepository) {
        this.carritoRepository = carritoRepository;
        this.productoRepository = productoRepository;
    }

    public List<Carrito> listar() {
        return carritoRepository.findAll();
    }

    // agrega o suma la cantidad si el producto ya esta en el carrito
    @Transactional
    public Carrito agregar(Long productoId, Integer cantidad) {
        if (cantidad == null || cantidad <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cantidad debe ser mayor que cero");
        }
        Producto producto = productoRepository.findById(productoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Producto no existe: " + productoId));

        Carrito item = carritoRepository.findByProductoId(productoId).orElseGet(() -> {
            Carrito nuevo = new Carrito();
            nuevo.setProducto(producto);
            nuevo.setCantidad(0);
            return nuevo;
        });

        int nuevaCantidad = item.getCantidad() + cantidad;
        if (nuevaCantidad > producto.getStock()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Stock insuficiente para: " + producto.getNombre());
        }

        item.setCantidad(nuevaCantidad);
        return carritoRepository.save(item);
    }

    // fija la cantidad exacta de un producto que ya esta en el carrito
    @Transactional
    public Carrito actualizar(Long productoId, Integer cantidad) {
        if (cantidad == null || cantidad <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La cantidad debe ser mayor que cero");
        }
        Carrito item = carritoRepository.findByProductoId(productoId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "El producto no esta en el carrito: " + productoId));
        if (cantidad > item.getProducto().getStock()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "Stock insuficiente para: " + item.getProducto().getNombre());
        }
        item.setCantidad(cantidad);
        return carritoRepository.save(item);
    }

    @Transactional
    public void eliminar(Long productoId) {
        carritoRepository.deleteByProductoId(productoId);
    }

    @Transactional
    public void vaciar() {
        carritoRepository.deleteAll();
    }
}
