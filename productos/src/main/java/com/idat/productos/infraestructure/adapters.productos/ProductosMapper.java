package com.idat.productos.infraestructure.adapters.productos;

import com.idat.productos.domain.model.Productos;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProductosMapper {
    ProductosMapper MAPPER = Mappers.getMapper(ProductosMapper.class);

    Productos toDomain(ProductosData entity);
    ProductosData toEntity(Productos domain);
}
