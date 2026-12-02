package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.RegulatoryType;
import com.ocmms.cmms.service.dto.RegulatoryTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RegulatoryType} and its DTO {@link RegulatoryTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface RegulatoryTypeMapper extends EntityMapper<RegulatoryTypeDTO, RegulatoryType> {
    @Mapping(target = "parentType", source = "parentType", qualifiedByName = "regulatoryTypeDescription")
    RegulatoryTypeDTO toDto(RegulatoryType s);

    @Named("regulatoryTypeDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    RegulatoryTypeDTO toDtoRegulatoryTypeDescription(RegulatoryType regulatoryType);
}
