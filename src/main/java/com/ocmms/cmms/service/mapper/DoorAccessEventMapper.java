package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.DoorAccessEvent;
import com.ocmms.cmms.service.dto.DoorAccessEventDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DoorAccessEvent} and its DTO {@link DoorAccessEventDTO}.
 */
@Mapper(componentModel = "spring")
public interface DoorAccessEventMapper extends EntityMapper<DoorAccessEventDTO, DoorAccessEvent> {}
