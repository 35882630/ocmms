package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OverhaulStandard;
import com.ocmms.cmms.service.dto.OverhaulStandardDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link OverhaulStandard} and its DTO {@link OverhaulStandardDTO}.
 */
@Mapper(componentModel = "spring")
public interface OverhaulStandardMapper extends EntityMapper<OverhaulStandardDTO, OverhaulStandard> {}
