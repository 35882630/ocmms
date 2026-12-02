package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.WorkTaskPriority;
import com.ocmms.cmms.service.dto.WorkTaskPriorityDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link WorkTaskPriority} and its DTO {@link WorkTaskPriorityDTO}.
 */
@Mapper(componentModel = "spring")
public interface WorkTaskPriorityMapper extends EntityMapper<WorkTaskPriorityDTO, WorkTaskPriority> {}
