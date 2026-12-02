package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.IncidentSeverity;
import com.ocmms.cmms.service.dto.IncidentSeverityDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link IncidentSeverity} and its DTO {@link IncidentSeverityDTO}.
 */
@Mapper(componentModel = "spring")
public interface IncidentSeverityMapper extends EntityMapper<IncidentSeverityDTO, IncidentSeverity> {}
