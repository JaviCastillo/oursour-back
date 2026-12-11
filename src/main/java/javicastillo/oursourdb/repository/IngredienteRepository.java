package javicastillo.oursourdb.repository;

import java.util.List;

import javicastillo.oursourdb.model.Ingrediente;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredienteRepository extends JpaRepository<Ingrediente, Long> {

    List<Ingrediente> findByCategoria(String categoria);
}