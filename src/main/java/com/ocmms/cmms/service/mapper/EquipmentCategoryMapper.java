package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.EquipmentCategory;
import com.ocmms.cmms.service.dto.EquipmentCategoryDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EquipmentCategory} and its DTO {@link EquipmentCategoryDTO}.
 */
@Mapper(componentModel = "spring")
public interface EquipmentCategoryMapper extends EntityMapper<EquipmentCategoryDTO, EquipmentCategory> {}
