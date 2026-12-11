package javicastillo.oursourdb.service;

import java.util.List;

import javicastillo.oursourdb.model.Receta;
import javicastillo.oursourdb.repository.RecetaRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class RecetaService {

    @Autowired
    private RecetaRepository recetaRepository;

    public List<Receta> listarTodas() {
        return recetaRepository.findAll();
    }

    public Receta buscarPorId(Long id) {
        return recetaRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Receta no encontrada: " + id));
    }

    public Receta crear(Receta receta) {
        receta.setId(null);
        if (receta.getBusquedas() == null) {
            receta.setBusquedas(0);
        }
        return recetaRepository.save(receta);
    }

    public Receta actualizar(Long id, Receta datos) {
        Receta existente = buscarPorId(id);
        existente.setNombre(datos.getNombre());
        existente.setEtiqueta(datos.getEtiqueta());
        existente.setIngredientes(datos.getIngredientes());
        existente.setPasos(datos.getPasos());
        existente.setColorHex(datos.getColorHex());
        existente.getProductoId().clear();
        if (datos.getProductoId() != null) {
            existente.getProductoId().addAll(datos.getProductoId());
        }
        return recetaRepository.save(existente);
    }

    public void eliminar(Long id) {
        recetaRepository.deleteById(id);
    }

    // Se llama cuando el cliente abre el detalle de una receta (métrica "más buscadas").
    public Receta registrarBusqueda(Long id) {
        Receta receta = buscarPorId(id);
        receta.setBusquedas(receta.getBusquedas() + 1);
        return recetaRepository.save(receta);
    }

    public List<Receta> masBuscadas() {
        return recetaRepository.findTop10ByOrderByBusquedasDesc();
    }
}
