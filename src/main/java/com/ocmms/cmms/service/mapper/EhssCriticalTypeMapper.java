package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.EhssCriticalType;
import com.ocmms.cmms.service.dto.EhssCriticalTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EhssCriticalType} and its DTO {@link EhssCriticalTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface EhssCriticalTypeMapper extends EntityMapper<EhssCriticalTypeDTO, EhssCriticalType> {
    @Mapping(target = "parentCriticalType", source = "parentCriticalType", qualifiedByName = "ehssCriticalTypeDescription")
    EhssCriticalTypeDTO toDto(EhssCriticalType s);

    @Named("ehssCriticalTypeDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    EhssCriticalTypeDTO toDtoEhssCriticalTypeDescription(EhssCriticalType ehssCriticalType);
}
