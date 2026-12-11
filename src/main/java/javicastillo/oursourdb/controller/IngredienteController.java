package javicastillo.oursourdb.controller;

import java.util.List;
import javicastillo.oursourdb.model.Ingrediente;
import javicastillo.oursourdb.service.IngredienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ingredientes")
@CrossOrigin(origins = "*")
public class IngredienteController {

    @Autowired
    private IngredienteService ingredienteService;

    // Usado tanto por el admin (CRUD) como por el cliente (listar para declarar ingredientes)
    @GetMapping
    public List<Ingrediente> listar() {
        return ingredienteService.listarTodos();
    }

    @GetMapping("/{id}")
    public Ingrediente buscar(@PathVariable Long id) {
        return ingredienteService.buscarPorId(id);
    }

    @PostMapping
    public Ingrediente crear(@RequestBody Ingrediente ingrediente) {
        return ingredienteService.crear(ingrediente);
    }

    @PutMapping("/{id}")
    public Ingrediente actualizar(@PathVariable Long id, @RequestBody Ingrediente ingrediente) {
        return ingredienteService.actualizar(id, ingrediente);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        ingredienteService.eliminar(id);
    }
}
