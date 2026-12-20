package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.InspectionStandard;
import com.ocmms.cmms.service.dto.InspectionStandardDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link InspectionStandard} and its DTO {@link InspectionStandardDTO}.
 */
@Mapper(componentModel = "spring")
public interface InspectionStandardMapper extends EntityMapper<InspectionStandardDTO, InspectionStandard> {}
