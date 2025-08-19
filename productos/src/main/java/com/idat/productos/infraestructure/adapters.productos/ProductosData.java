package com.idat.productos.infraestructure.adapters.productos;

import jakarta.persistence.*;

@Entity
@Table(name = "producto")
public class ProductosData {

    public ProductosData() {}

    public ProductosData(Long idProducto, String nombre, String categoria,
                         Double precio, Integer stock, Long idProveedor, int active) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
        this.idProveedor = idProveedor;
        this.active = active;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_producto")
    private Long idProducto;

    @Column(name = "nombre", length = 120, nullable = false)
    private String nombre;

    @Column(name = "categoria", length = 60)
    private String categoria;

    @Column(name = "precio", nullable = false)
    private Double precio;

    @Column(name = "stock", nullable = false)
    private Integer stock;

    @Column(name = "id_proveedor")
    private Long idProveedor; // FK simple

    @Column(name = "active", nullable = false)
    private int active;

    // Getters y Setters
    public Long getIdProducto() { return idProducto; }
    public void setIdProducto(Long idProducto) { this.idProducto = idProducto; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public Double getPrecio() { return precio; }
    public void setPrecio(Double precio) { this.precio = precio; }

    public Integer getStock() { return stock; }
    public void setStock(Integer stock) { this.stock = stock; }

    public Long getIdProveedor() { return idProveedor; }
    public void setIdProveedor(Long idProveedor) { this.idProveedor = idProveedor; }

    public int getActive() { return active; }
    public void setActive(int active) { this.active = active; }
}
