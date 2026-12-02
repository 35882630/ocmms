package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.IncidentCategory;
import com.ocmms.cmms.service.dto.IncidentCategoryDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link IncidentCategory} and its DTO {@link IncidentCategoryDTO}.
 */
@Mapper(componentModel = "spring")
public interface IncidentCategoryMapper extends EntityMapper<IncidentCategoryDTO, IncidentCategory> {}
