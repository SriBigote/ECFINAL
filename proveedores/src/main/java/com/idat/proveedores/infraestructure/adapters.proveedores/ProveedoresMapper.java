package com.idat.proveedores.infraestructure.adapters.proveedores;

import com.idat.proveedores.domain.model.Proveedores;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProveedoresMapper {
    ProveedoresMapper MAPPER = Mappers.getMapper(ProveedoresMapper.class);

    Proveedores toDomain(ProveedoresData entity);
    ProveedoresData toEntity(Proveedores domain);
}
