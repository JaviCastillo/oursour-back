package javicastillo.oursourdb.repository;

import java.util.List;

import javicastillo.oursourdb.model.Producto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ProductoRepository extends JpaRepository<Producto, Long> {

    // Métrica: productos más vendidos, sumando cantidades de todos los detalles de pedido.
    @Query("""
        SELECT p.nombre, COALESCE(SUM(d.cantidad), 0)
        FROM Producto p LEFT JOIN DetallePedido d ON d.producto = p
        GROUP BY p.nombre
        ORDER BY COALESCE(SUM(d.cantidad), 0) DESC
        """)
    List<Object[]> productosMasVendidos();
}
