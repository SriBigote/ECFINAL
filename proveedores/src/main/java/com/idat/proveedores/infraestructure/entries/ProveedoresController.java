package com.idat.proveedores.infraestructure.entries;

import com.idat.proveedores.domain.model.Proveedores;
import com.idat.proveedores.domain.service.ProveedoresService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/instituto/proveedores/")
public class ProveedoresController {

    private final ProveedoresService proveedoresService;

    public ProveedoresController(ProveedoresService proveedoresService) {
        this.proveedoresService = proveedoresService;
    }

    @GetMapping
    public List<Proveedores> getAll() {
        return proveedoresService.findAll();
    }

    @GetMapping("/{idProveedor}")
    public ResponseEntity<Proveedores> getById(@PathVariable Long idProveedor) {
        return ResponseEntity.ok(proveedoresService.findById(idProveedor));
    }

    @PostMapping
    public ResponseEntity<Proveedores> create(@RequestBody Proveedores proveedor) {
        return ResponseEntity.status(HttpStatus.CREATED).body(proveedoresService.save(proveedor));
    }

    @PutMapping("/{idProveedor}")
    public ResponseEntity<Proveedores> update(@PathVariable Long idProveedor, @RequestBody Proveedores proveedor) {
        return ResponseEntity.ok(proveedoresService.update(idProveedor, proveedor));
    }

    @DeleteMapping("/{idProveedor}")
    public ResponseEntity<Void> delete(@PathVariable Long idProveedor) {
        proveedoresService.delete(idProveedor);
        return ResponseEntity.noContent().build();
    }
}
