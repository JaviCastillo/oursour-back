package javicastillo.oursourdb.service;

import java.util.List;
import javicastillo.oursourdb.model.Ingrediente;
import javicastillo.oursourdb.repository.IngredienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class IngredienteService {

    @Autowired
    private IngredienteRepository ingredienteRepository;

    public List<Ingrediente> listarTodos() {
        return ingredienteRepository.findAll();
    }

    public Ingrediente buscarPorId(Long id) {
        return ingredienteRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Ingrediente no encontrado: " + id));
    }

    public Ingrediente crear(Ingrediente ingrediente) {
        ingrediente.setId(null);
        return ingredienteRepository.save(ingrediente);
    }

    public Ingrediente actualizar(Long id, Ingrediente datos) {
        Ingrediente existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setCategoria(datos.getCategoria());
        return ingredienteRepository.save(existente);
    }

    public void eliminar(Long id) {
        ingredienteRepository.deleteById(id);
    }

}
