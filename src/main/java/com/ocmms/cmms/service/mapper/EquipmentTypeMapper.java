package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.EquipmentType;
import com.ocmms.cmms.service.dto.EquipmentTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EquipmentType} and its DTO {@link EquipmentTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface EquipmentTypeMapper extends EntityMapper<EquipmentTypeDTO, EquipmentType> {
    @Mapping(target = "parentEquipmentType", source = "parentEquipmentType", qualifiedByName = "equipmentTypeDescription")
    EquipmentTypeDTO toDto(EquipmentType s);

    @Named("equipmentTypeDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    EquipmentTypeDTO toDtoEquipmentTypeDescription(EquipmentType equipmentType);
}
