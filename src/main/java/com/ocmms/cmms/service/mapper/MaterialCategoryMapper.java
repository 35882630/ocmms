package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MaterialCategory;
import com.ocmms.cmms.service.dto.MaterialCategoryDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaterialCategory} and its DTO {@link MaterialCategoryDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaterialCategoryMapper extends EntityMapper<MaterialCategoryDTO, MaterialCategory> {}
