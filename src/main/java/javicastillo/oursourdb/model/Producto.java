package javicastillo.oursourdb.model;

import jakarta.persistence.*;

@Entity
@Table(name = "productos")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private Integer precio;

    @Column(nullable = false)
    private Integer stock;

    private Long colorHex;

    public Producto() {
    }

    public Producto(String nombre, Integer precio, Integer stock, Long colorHex) {
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.colorHex = colorHex;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getPrecio() { return precio; }
    public void setPrecio(Integer precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Long getColorHex() { return colorHex; }
    public void setColorHex(Long colorHex) { this.colorHex = colorHex; }
}
