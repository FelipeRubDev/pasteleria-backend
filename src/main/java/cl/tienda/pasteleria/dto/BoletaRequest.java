package cl.tienda.pasteleria.dto;

import java.util.List;

public record BoletaRequest(List<ItemRequest> items) {

    public record ItemRequest(Long productoId, Integer cantidad) {
    }
}
