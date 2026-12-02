package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.AlarmPriority;
import com.ocmms.cmms.service.dto.AlarmPriorityDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AlarmPriority} and its DTO {@link AlarmPriorityDTO}.
 */
@Mapper(componentModel = "spring")
public interface AlarmPriorityMapper extends EntityMapper<AlarmPriorityDTO, AlarmPriority> {}
