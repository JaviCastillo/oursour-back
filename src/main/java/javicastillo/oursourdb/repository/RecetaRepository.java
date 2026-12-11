package javicastillo.oursourdb.repository;

import java.util.List;

import javicastillo.oursourdb.model.Receta;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RecetaRepository extends JpaRepository<Receta, Long> {

    // Métrica: recetas más buscadas
    List<Receta> findTop10ByOrderByBusquedasDesc();
}