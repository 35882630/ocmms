package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.IncidentType;
import com.ocmms.cmms.service.dto.IncidentTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link IncidentType} and its DTO {@link IncidentTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface IncidentTypeMapper extends EntityMapper<IncidentTypeDTO, IncidentType> {}
