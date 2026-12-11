package javicastillo.oursourdb.service;

import java.util.List;

import javicastillo.oursourdb.dto.PedidoRequest;
import javicastillo.oursourdb.model.DetallePedido;
import javicastillo.oursourdb.model.EstadoPedido;
import javicastillo.oursourdb.model.Pedido;
import javicastillo.oursourdb.model.Producto;
import javicastillo.oursourdb.model.Usuario;
import javicastillo.oursourdb.repository.PedidoRepository;
import javicastillo.oursourdb.repository.ProductoRepository;
import javicastillo.oursourdb.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private ProductoRepository productoRepository;

    public List<Pedido> listarTodos() {
        return pedidoRepository.findAll();
    }

    public List<Pedido> listarPorUsuario(Long usuarioId) {
        return pedidoRepository.findByUsuario_Id(usuarioId);
    }

    public Pedido buscarPorId(Long id) {
        return pedidoRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Pedido no encontrado: " + id));
    }

    // Crea el pedido a partir del carro del cliente y descuenta el stock.
    @Transactional
    public Pedido crearDesdeCarrito(PedidoRequest request) {
        Usuario usuario = usuarioRepository.findById(request.getUsuarioId())
            .orElseThrow(() -> new RuntimeException("Usuario no encontrado: " + request.getUsuarioId()));

        Pedido pedido = new Pedido(usuario);
        int total = 0;

        for (var item : request.getItems()) {
            Producto producto = productoRepository.findById(item.getProductoId())
                .orElseThrow(() -> new RuntimeException("Producto no encontrado: " + item.getProductoId()));

            if (producto.getStock() < item.getCantidad()) {
                throw new RuntimeException("Stock insuficiente para " + producto.getNombre());
            }
            producto.setStock(producto.getStock() - item.getCantidad());
            productoRepository.save(producto);

            pedido.getDetalles().add(
                new DetallePedido(pedido, producto, item.getCantidad(), producto.getPrecio()));
            total += producto.getPrecio() * item.getCantidad();
        }

        // Mismo criterio que la app: envío de $3.990 si el subtotal es menor a $50.000
        int envio = (total > 0 && total < 50000) ? 3990 : 0;
        pedido.setTotal(total + envio);
        pedido.setEstado(EstadoPedido.SOLICITADO);
        return pedidoRepository.save(pedido);
    }

    public Pedido cambiarEstado(Long id, EstadoPedido nuevoEstado) {
        Pedido pedido = buscarPorId(id);
        pedido.setEstado(nuevoEstado);
        return pedidoRepository.save(pedido);
    }

    public void eliminar(Long id) {
        pedidoRepository.deleteById(id);
    }
}
