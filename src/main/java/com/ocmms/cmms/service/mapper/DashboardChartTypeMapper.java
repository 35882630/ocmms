package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.DashboardChartType;
import com.ocmms.cmms.service.dto.DashboardChartTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DashboardChartType} and its DTO {@link DashboardChartTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface DashboardChartTypeMapper extends EntityMapper<DashboardChartTypeDTO, DashboardChartType> {}
