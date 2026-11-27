package cl.tienda.pasteleria.service;

import cl.tienda.pasteleria.model.Boleta;
import cl.tienda.pasteleria.model.DetalleBoleta;
import cl.tienda.pasteleria.model.Producto;
import cl.tienda.pasteleria.model.Usuario;
import cl.tienda.pasteleria.repository.BoletaRepository;
import cl.tienda.pasteleria.repository.ProductoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class BoletaService {

    private final BoletaRepository boletaRepository;
    private final ProductoRepository productoRepository;

    public BoletaService(BoletaRepository boletaRepository, ProductoRepository productoRepository) {
        this.boletaRepository = boletaRepository;
        this.productoRepository = productoRepository;
    }

    // crea la boleta: valida stock, lo descuenta y calcula el total, todo en una transaccion
    @Transactional
    public Boleta crearBoleta(Usuario usuario, java.util.List<cl.tienda.pasteleria.dto.BoletaRequest.ItemRequest> items) {
        Boleta boleta = new Boleta();
        boleta.setFecha(LocalDateTime.now());
        boleta.setUsuario(usuario);

        BigDecimal total = BigDecimal.ZERO;
        for (cl.tienda.pasteleria.dto.BoletaRequest.ItemRequest item : items) {
            Producto producto = productoRepository.findById(item.productoId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                            "Producto no existe: " + item.productoId()));
            if (producto.getStock() < item.cantidad()) {
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Stock insuficiente para: " + producto.getNombre());
            }
            producto.setStock(producto.getStock() - item.cantidad());

            DetalleBoleta detalle = new DetalleBoleta();
            detalle.setProducto(producto);
            detalle.setCantidad(item.cantidad());
            detalle.setPrecioUnitario(producto.getPrecio());
            detalle.setBoleta(boleta);
            boleta.getDetalles().add(detalle);

            total = total.add(producto.getPrecio().multiply(BigDecimal.valueOf(item.cantidad())));
        }
        boleta.setTotal(total);
        return boletaRepository.save(boleta);
    }

    public java.util.List<Boleta> listarDeUsuario(Usuario usuario, boolean esAdminOVendedor) {
        if (esAdminOVendedor) {
            return boletaRepository.findAll();
        }
        return boletaRepository.findByUsuarioEmail(usuario.getEmail());
    }
}
