package javicastillo.oursourdb.controller;

import java.util.List;

import javicastillo.oursourdb.model.Receta;
import javicastillo.oursourdb.service.RecetaService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/recetas")
@CrossOrigin(origins = "*")
public class RecetaController {

    @Autowired
    private RecetaService recetaService;

    @GetMapping
    public List<Receta> listar() {
        return recetaService.listarTodas();
    }

    @GetMapping("/{id}")
    public Receta buscar(@PathVariable Long id) {
        return recetaService.buscarPorId(id);
    }

    @PostMapping
    public Receta crear(@RequestBody Receta receta) {
        return recetaService.crear(receta);
    }

    @PutMapping("/{id}")
    public Receta actualizar(@PathVariable Long id, @RequestBody Receta receta) {
        return recetaService.actualizar(id, receta);
    }

    // El cliente abrió el detalle de la receta: suma una búsqueda.
    @PostMapping("/{id}/busqueda")
    public Receta registrarBusqueda(@PathVariable Long id) {
        return recetaService.registrarBusqueda(id);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        recetaService.eliminar(id);
    }
}
