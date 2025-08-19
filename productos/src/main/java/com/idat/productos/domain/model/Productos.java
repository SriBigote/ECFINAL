package com.idat.productos.domain.model;

public record Productos(
        Long idProducto,
        String nombre,
        String categoria,
        Double precio,
        Integer stock,
        Long idProveedor,
        int active
) {

}

