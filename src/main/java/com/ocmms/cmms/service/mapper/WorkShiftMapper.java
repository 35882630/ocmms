package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.WorkShift;
import com.ocmms.cmms.service.dto.WorkShiftDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link WorkShift} and its DTO {@link WorkShiftDTO}.
 */
@Mapper(componentModel = "spring")
public interface WorkShiftMapper extends EntityMapper<WorkShiftDTO, WorkShift> {}
