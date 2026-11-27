package cl.tienda.pasteleria.repository;

import cl.tienda.pasteleria.model.Carrito;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CarritoRepository extends JpaRepository<Carrito, Long> {
    Optional<Carrito> findByProductoId(Long productoId);
    void deleteByProductoId(Long productoId);
}
