package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.SafetyOperationDay;
import com.ocmms.cmms.service.dto.SafetyOperationDayDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link SafetyOperationDay} and its DTO {@link SafetyOperationDayDTO}.
 */
@Mapper(componentModel = "spring")
public interface SafetyOperationDayMapper extends EntityMapper<SafetyOperationDayDTO, SafetyOperationDay> {}
