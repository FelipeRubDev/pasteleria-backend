package cl.tienda.pasteleria.repository;

import cl.tienda.pasteleria.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
