package javicastillo.oursourdb.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "recetas")
public class Receta {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(length = 1000)
    private String etiqueta;

    @Column(length = 1000)
    private String ingredientes;

    // Pasos separados por el caracter |
    @Column(length = 2000)
    private String pasos;

    private Long colorHex;

    // IDs de los productos (mix sour) asociados a la receta
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "receta_producto", joinColumns = @JoinColumn(name = "receta_id"))
    @Column(name = "producto_id")
    private List<Long> productoId = new ArrayList<>();

    @Column(nullable = false)
    private Integer busquedas = 0;

    public Receta() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getEtiqueta() { return etiqueta; }
    public void setEtiqueta(String etiqueta) { this.etiqueta = etiqueta; }

    public String getIngredientes() { return ingredientes; }
    public void setIngredientes(String ingredientes) { this.ingredientes = ingredientes; }

    public String getPasos() { return pasos; }
    public void setPasos(String pasos) { this.pasos = pasos; }

    public Long getColorHex() { return colorHex; }
    public void setColorHex(Long colorHex) { this.colorHex = colorHex; }

    public List<Long> getProductoId() { return productoId; }
    public void setProductoId(List<Long> productoId) { this.productoId = productoId; }

    public Integer getBusquedas() { return busquedas; }
    public void setBusquedas(Integer busquedas) { this.busquedas = busquedas; }
}