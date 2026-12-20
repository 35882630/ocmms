package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MaintenanceStandard;
import com.ocmms.cmms.domain.MaintenanceStandardItem;
import com.ocmms.cmms.service.dto.MaintenanceStandardDTO;
import com.ocmms.cmms.service.dto.MaintenanceStandardItemDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaintenanceStandardItem} and its DTO {@link MaintenanceStandardItemDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaintenanceStandardItemMapper extends EntityMapper<MaintenanceStandardItemDTO, MaintenanceStandardItem> {
    @Mapping(target = "standard", source = "standard", qualifiedByName = "maintenanceStandardStandardCode")
    MaintenanceStandardItemDTO toDto(MaintenanceStandardItem s);

    @Named("maintenanceStandardStandardCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "standardCode", source = "standardCode")
    MaintenanceStandardDTO toDtoMaintenanceStandardStandardCode(MaintenanceStandard maintenanceStandard);
}
