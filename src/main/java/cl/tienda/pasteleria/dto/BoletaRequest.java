package cl.tienda.pasteleria.dto;

import java.util.List;

public record BoletaRequest(List<ItemRequest> items, String direccion, String entrega) {

    public BoletaRequest(List<ItemRequest> items) {
        this(items, "", "Retiro en tienda");
    }

    public record ItemRequest(Long productoId, Integer cantidad) {
    }
}
