package cl.tienda.pasteleria.repository;

import cl.tienda.pasteleria.model.Boleta;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BoletaRepository extends JpaRepository<Boleta, Long> {
    List<Boleta> findByUsuarioEmail(String email);
}
