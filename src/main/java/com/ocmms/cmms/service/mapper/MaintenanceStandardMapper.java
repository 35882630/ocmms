package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MaintenanceStandard;
import com.ocmms.cmms.service.dto.MaintenanceStandardDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaintenanceStandard} and its DTO {@link MaintenanceStandardDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaintenanceStandardMapper extends EntityMapper<MaintenanceStandardDTO, MaintenanceStandard> {}
