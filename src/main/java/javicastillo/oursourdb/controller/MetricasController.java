package javicastillo.oursourdb.controller;

import java.util.List;

import javicastillo.oursourdb.model.Receta;
import javicastillo.oursourdb.service.ProductoService;
import javicastillo.oursourdb.service.RecetaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

/** Caso de uso administrador: ver métricas de recetas y productos. */
@RestController
@RequestMapping("/api/metricas")
@CrossOrigin(origins = "*")
public class MetricasController {

    @Autowired
    private RecetaService recetaService;

    @Autowired
    private ProductoService productoService;

    @GetMapping("/recetas-mas-buscadas")
    public List<Receta> recetasMasBuscadas() {
        return recetaService.masBuscadas();
    }

    // Cada fila: [nombre, totalVendido]
    @GetMapping("/productos-mas-vendidos")
    public List<Object[]> productosMasVendidos() {
        return productoService.masVendidos();
    }
}
