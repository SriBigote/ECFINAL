package com.idat.proveedores.domain.service;

import com.idat.proveedores.domain.model.Proveedores;
import com.idat.proveedores.domain.model.ProveedoresRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProveedoresServiceImpl implements ProveedoresService {

    private final ProveedoresRepository proveedoresRepository;

    public ProveedoresServiceImpl(ProveedoresRepository proveedoresRepository) {
        this.proveedoresRepository = proveedoresRepository;
    }

    @Override
    public List<Proveedores> findAll() {
        return proveedoresRepository.findAll();
    }

    @Override
    public Proveedores findById(Long idProveedor) {
        return proveedoresRepository.findById(idProveedor);
    }

    @Override
    public Proveedores save(Proveedores proveedor) {
        return proveedoresRepository.save(proveedor);
    }

    @Override
    public Proveedores update(Long idProveedor, Proveedores proveedor) {
        return proveedoresRepository.update(idProveedor, proveedor);
    }

    @Override
    public void delete(Long idProveedor) {
        proveedoresRepository.delete(idProveedor);
    }
}
