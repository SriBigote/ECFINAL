package com.idat.proveedores.infraestructure.adapters.proveedores;

import com.idat.proveedores.domain.model.Proveedores;
import com.idat.proveedores.domain.model.ProveedoresRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProveedoresAdapter implements ProveedoresRepository {

    private final ProveedoresDataRepository proveedoresDataRepository;

    public ProveedoresAdapter(ProveedoresDataRepository proveedoresDataRepository) {
        this.proveedoresDataRepository = proveedoresDataRepository;
    }

    @Override
    public List<Proveedores> findAll() {
        return proveedoresDataRepository.findAll()
                .stream()
                .filter(pd -> pd.getActive() != 0)
                .map(ProveedoresMapper.MAPPER::toDomain)
                .toList();
    }

    @Override
    public Proveedores findById(Long idProveedor) {
        Optional<ProveedoresData> data = proveedoresDataRepository.findById(idProveedor);
        return data
                .filter(pd -> pd.getActive() == 1)
                .map(ProveedoresMapper.MAPPER::toDomain)
                .orElse(null);
    }

    @Override
    public Proveedores save(Proveedores proveedor) {
        ProveedoresData entity = ProveedoresMapper.MAPPER.toEntity(proveedor);
        entity.setIdProveedor(null); // autoincremental
        ProveedoresData saved = proveedoresDataRepository.save(entity);
        return ProveedoresMapper.MAPPER.toDomain(saved);
    }

    @Override
    public Proveedores update(Long idProveedor, Proveedores proveedor) {
        if (proveedoresDataRepository.existsById(idProveedor)) {
            ProveedoresData toSave = ProveedoresMapper.MAPPER.toEntity(proveedor);
            toSave.setIdProveedor(idProveedor);
            return ProveedoresMapper.MAPPER.toDomain(proveedoresDataRepository.save(toSave));
        }
        return null;
    }

    @Override
    public void delete(Long idProveedor) {
        if (proveedoresDataRepository.existsById(idProveedor)) {
            proveedoresDataRepository.deleteById(idProveedor); // físico; si prefieres soft, setActive(0)
        }
    }
}
