package com.idat.productos.infraestructure.entries;

import com.idat.productos.domain.model.Productos;
import com.idat.productos.domain.service.ProductosService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/instituto/productos/")
public class ProductosController {

    @Autowired
    private ProductosService productosService;

    @GetMapping
    public List<Productos> getAllProductos() {
        return productosService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Productos> getProductoById(@PathVariable("id") Long id) {
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(productosService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Productos> createProducto(@RequestBody Productos producto) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(productosService.save(producto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Productos> updateProducto(@PathVariable("id") Long id,
                                                    @RequestBody Productos producto) {
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(productosService.update(id, producto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProductoById(@PathVariable("id") Long id) {
        productosService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
