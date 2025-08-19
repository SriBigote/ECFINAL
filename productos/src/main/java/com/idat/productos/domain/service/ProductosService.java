package com.idat.productos.domain.service;

import com.idat.productos.domain.model.Productos;
import java.util.List;

public interface ProductosService {
    List<Productos> findAll();
    Productos findById(Long idProducto);
    Productos save(Productos producto);
    Productos update(Long idProducto, Productos producto);
    void delete(Long idProducto);
}
