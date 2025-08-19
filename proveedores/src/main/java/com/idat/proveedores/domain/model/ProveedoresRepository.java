package com.idat.proveedores.domain.model;

import java.util.List;

public interface ProveedoresRepository {
    List<Proveedores> findAll();
    Proveedores findById(Long idProveedor);
    Proveedores save(Proveedores proveedor);
    Proveedores update(Long idProveedor, Proveedores proveedor);
    void delete(Long idProveedor);
}
