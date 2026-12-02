package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MaterialType;
import com.ocmms.cmms.service.dto.MaterialTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaterialType} and its DTO {@link MaterialTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaterialTypeMapper extends EntityMapper<MaterialTypeDTO, MaterialType> {}
