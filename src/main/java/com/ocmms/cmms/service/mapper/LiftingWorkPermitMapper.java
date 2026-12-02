package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.LiftingWorkPermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.service.dto.LiftingWorkPermitDTO;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link LiftingWorkPermit} and its DTO {@link LiftingWorkPermitDTO}.
 */
@Mapper(componentModel = "spring")
public interface LiftingWorkPermitMapper extends EntityMapper<LiftingWorkPermitDTO, LiftingWorkPermit> {
    @Mapping(target = "workPermit", source = "workPermit", qualifiedByName = "workPermitPermitNumber")
    LiftingWorkPermitDTO toDto(LiftingWorkPermit s);

    @Named("workPermitPermitNumber")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "permitNumber", source = "permitNumber")
    WorkPermitDTO toDtoWorkPermitPermitNumber(WorkPermit workPermit);
}
