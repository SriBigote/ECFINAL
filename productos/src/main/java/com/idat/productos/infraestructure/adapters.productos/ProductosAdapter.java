package com.idat.productos.infraestructure.adapters.productos;

import com.idat.productos.domain.model.Productos;
import com.idat.productos.domain.model.ProductosRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class ProductosAdapter implements ProductosRepository {

    private final ProductosDataRepository productosDataRepository;

    public ProductosAdapter(ProductosDataRepository productosDataRepository) {
        this.productosDataRepository = productosDataRepository;
    }

    @Override
    public List<Productos> findAll() {
        return productosDataRepository.findAll()
                .stream()
                .filter(pd -> pd.getActive() != 0)
                .map(ProductosMapper.MAPPER::toDomain)
                .toList();
    }

    @Override
    public Productos findById(Long idProducto) {
        Optional<ProductosData> productoData = productosDataRepository.findById(idProducto);
        return productoData
                .filter(pd -> pd.getActive() == 1)
                .map(ProductosMapper.MAPPER::toDomain)
                .orElse(null);
    }

    @Override
    public Productos save(Productos producto) {
        ProductosData entity = ProductosMapper.MAPPER.toEntity(producto);
        // id autogenerado: dejamos idProducto en null
        entity.setIdProducto(null);
        ProductosData saved = productosDataRepository.save(entity);
        return ProductosMapper.MAPPER.toDomain(saved);
    }

    @Override
    public Productos update(Long idProducto, Productos producto) {
        if (productosDataRepository.existsById(idProducto)) {
            ProductosData toSave = ProductosMapper.MAPPER.toEntity(producto);
            toSave.setIdProducto(idProducto);
            return ProductosMapper.MAPPER.toDomain(productosDataRepository.save(toSave));
        }
        return null;
    }

    @Override
    public void delete(Long idProducto) {
        if (productosDataRepository.existsById(idProducto)) {
            productosDataRepository.deleteById(idProducto); // delete físico
            // Si prefieres soft-delete: cargar entidad, setActive(0), save(...)
        }
    }
}
