package com.idat.proveedores.domain.service;

import com.idat.proveedores.domain.model.Proveedores;
import java.util.List;

public interface ProveedoresService {
    List<Proveedores> findAll();
    Proveedores findById(Long idProveedor);
    Proveedores save(Proveedores proveedor);
    Proveedores update(Long idProveedor, Proveedores proveedor);
    void delete(Long idProveedor);
}
