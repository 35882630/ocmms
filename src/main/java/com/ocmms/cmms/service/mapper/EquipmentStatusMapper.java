package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.EquipmentStatus;
import com.ocmms.cmms.service.dto.EquipmentStatusDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link EquipmentStatus} and its DTO {@link EquipmentStatusDTO}.
 */
@Mapper(componentModel = "spring")
public interface EquipmentStatusMapper extends EntityMapper<EquipmentStatusDTO, EquipmentStatus> {}
