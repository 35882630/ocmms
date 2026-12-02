package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.DashboardPeriodType;
import com.ocmms.cmms.service.dto.DashboardPeriodTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DashboardPeriodType} and its DTO {@link DashboardPeriodTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface DashboardPeriodTypeMapper extends EntityMapper<DashboardPeriodTypeDTO, DashboardPeriodType> {}
