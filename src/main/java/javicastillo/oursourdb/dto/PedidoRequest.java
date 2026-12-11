package javicastillo.oursourdb.dto;

import java.util.List;

/** Cuerpo esperado en POST /api/pedidos: el carro de compras del cliente. */
public class PedidoRequest {

    private Long usuarioId;
    private List<ItemPedidoRequest> items;

    public PedidoRequest() {
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public List<ItemPedidoRequest> getItems() {
        return items;
    }

    public void setItems(List<ItemPedidoRequest> items) {
        this.items = items;
    }
}
