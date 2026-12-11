package javicastillo.oursourdb.controller;

import java.util.List;
import javicastillo.oursourdb.dto.PedidoRequest;
import javicastillo.oursourdb.model.EstadoPedido;
import javicastillo.oursourdb.model.Pedido;
import javicastillo.oursourdb.service.PedidoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
@CrossOrigin(origins = "*")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    // Admin: ver todos los pedidos
    @GetMapping
    public List<Pedido> listar() {
        return pedidoService.listarTodos();
    }

    // Cliente: ver sus propios pedidos
    @GetMapping("/usuario/{usuarioId}")
    public List<Pedido> listarPorUsuario(@PathVariable Long usuarioId) {
        return pedidoService.listarPorUsuario(usuarioId);
    }

    @GetMapping("/{id}")
    public Pedido buscar(@PathVariable Long id) {
        return pedidoService.buscarPorId(id);
    }

    // Caso de uso cliente: "Confirmar pedido" desde el carrito.
    @PostMapping
    public Pedido crear(@RequestBody PedidoRequest request) {
        return pedidoService.crearDesdeCarrito(request);
    }

    // Admin: actualizar el estado (SOLICITADO -> EN_PREPARACION -> ENTREGADO, o CANCELADO).
    @PutMapping("/{id}/estado")
    public Pedido cambiarEstado(@PathVariable Long id, @RequestParam EstadoPedido nuevoEstado) {
        return pedidoService.cambiarEstado(id, nuevoEstado);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        pedidoService.eliminar(id);
    }
}
