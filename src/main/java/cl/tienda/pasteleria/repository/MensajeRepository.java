package cl.tienda.pasteleria.repository;

import cl.tienda.pasteleria.model.Mensaje;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MensajeRepository extends JpaRepository<Mensaje, Long> {
}
