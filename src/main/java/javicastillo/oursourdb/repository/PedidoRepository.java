package javicastillo.oursourdb.repository;

import java.util.List;
import javicastillo.oursourdb.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
    List<Pedido> findByUsuario_Id(Long usuarioId);
}
