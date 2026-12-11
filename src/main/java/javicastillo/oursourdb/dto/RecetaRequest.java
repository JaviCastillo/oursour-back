package javicastillo.oursourdb.dto;

import java.util.List;

/** Cuerpo esperado en POST/PUT /api/recetas (admin: crear/editar receta). */
public class RecetaRequest {

    private String titulo;
    private String pasos;
    private String tiempoPreparacion;
    private String tipo;
    private Long productoId;
    private List<Long> ingredienteIds;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getPasos() {
        return pasos;
    }

    public void setPasos(String pasos) {
        this.pasos = pasos;
    }

    public String getTiempoPreparacion() {
        return tiempoPreparacion;
    }

    public void setTiempoPreparacion(String tiempoPreparacion) {
        this.tiempoPreparacion = tiempoPreparacion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Long getProductoId() {
        return productoId;
    }

    public void setProductoId(Long productoId) {
        this.productoId = productoId;
    }

    public List<Long> getIngredienteIds() {
        return ingredienteIds;
    }

    public void setIngredienteIds(List<Long> ingredienteIds) {
        this.ingredienteIds = ingredienteIds;
    }
}
