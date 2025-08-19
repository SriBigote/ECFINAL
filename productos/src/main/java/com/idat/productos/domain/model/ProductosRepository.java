package com.idat.productos.domain.model;

import java.util.List;

public interface ProductosRepository {
    List<Productos> findAll();

    Productos findById(Long idProducto);

    Productos save(Productos producto);

    Productos update(Long idProducto, Productos producto);

    void delete(Long idProducto);
}
