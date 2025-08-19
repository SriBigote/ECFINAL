package com.idat.proveedores.domain.model;

public record Proveedores(
        Long idProveedor,
        String nombre,
        String telefono,
        String email,
        int active
) {}
