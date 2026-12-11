package javicastillo.oursourdb.controller;

import java.util.List;
import java.util.Map;
import javicastillo.oursourdb.model.Usuario;
import javicastillo.oursourdb.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*") // TODO: restringir a los orígenes reales antes de entregar
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // CRUD admin: "Gestionar usuarios"
    @GetMapping
    public List<Usuario> listar() {
        return usuarioService.listarTodos();
    }

    @GetMapping("/{id}")
    public Usuario buscar(@PathVariable Long id) {
        return usuarioService.buscarPorId(id);
    }

    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable Long id, @RequestBody Usuario usuario) {
        return usuarioService.actualizar(id, usuario);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        usuarioService.eliminar(id);
    }

    // Flujo público: registro y login del cliente
    @PostMapping("/registro")
    public Usuario registrar(@RequestBody Usuario usuario) {
        return usuarioService.registrar(usuario);
    }

    @PostMapping("/login")
    public Usuario login(@RequestBody Map<String, String> credenciales) {
        return usuarioService.login(credenciales.get("email"), credenciales.get("password"));
    }
}
