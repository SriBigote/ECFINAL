package com.idat.productos.domain.service;

import com.idat.productos.domain.model.Productos;
import com.idat.productos.domain.model.ProductosRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductosServiceImpl implements ProductosService {

    private final ProductosRepository productosRepository;

    public ProductosServiceImpl(ProductosRepository productosRepository) {
        this.productosRepository = productosRepository;
    }

    @Override
    public List<Productos> findAll() {
        return productosRepository.findAll();
    }

    @Override
    public Productos findById(Long idProducto) {
        return productosRepository.findById(idProducto);
    }

    @Override
    public Productos save(Productos producto) {
        // La PK se autogenera en la BD (AUTO_INCREMENT). Enviamos null en idProducto.
        Productos toSave = new Productos(
                null,                           // idProducto (lo genera MySQL)
                producto.nombre(),
                producto.categoria(),
                producto.precio(),
                producto.stock(),
                producto.idProveedor(),         // relación con proveedor (opcional)
                producto.active()
        );
        return productosRepository.save(toSave);
    }

    @Override
    public Productos update(Long idProducto, Productos producto) {
        // Mantenemos el idProducto que llega por path y actualizamos el resto
        Productos toUpdate = new Productos(
                idProducto,
                producto.nombre(),
                producto.categoria(),
                producto.precio(),
                producto.stock(),
                producto.idProveedor(),
                producto.active()
        );
        return productosRepository.update(idProducto, toUpdate);
    }

    @Override
    public void delete(Long idProducto) {
        productosRepository.delete(idProducto);
    }
}
