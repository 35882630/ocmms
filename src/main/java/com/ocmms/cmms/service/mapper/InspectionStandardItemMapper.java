package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.InspectionStandard;
import com.ocmms.cmms.domain.InspectionStandardItem;
import com.ocmms.cmms.service.dto.InspectionStandardDTO;
import com.ocmms.cmms.service.dto.InspectionStandardItemDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link InspectionStandardItem} and its DTO {@link InspectionStandardItemDTO}.
 */
@Mapper(componentModel = "spring")
public interface InspectionStandardItemMapper extends EntityMapper<InspectionStandardItemDTO, InspectionStandardItem> {
    @Mapping(target = "standard", source = "standard", qualifiedByName = "inspectionStandardStandardCode")
    InspectionStandardItemDTO toDto(InspectionStandardItem s);

    @Named("inspectionStandardStandardCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "standardCode", source = "standardCode")
    InspectionStandardDTO toDtoInspectionStandardStandardCode(InspectionStandard inspectionStandard);
}
