package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.SpecialEquipment;
import com.ocmms.cmms.service.dto.SpecialEquipmentDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link SpecialEquipment} and its DTO {@link SpecialEquipmentDTO}.
 */
@Mapper(componentModel = "spring")
public interface SpecialEquipmentMapper extends EntityMapper<SpecialEquipmentDTO, SpecialEquipment> {}
