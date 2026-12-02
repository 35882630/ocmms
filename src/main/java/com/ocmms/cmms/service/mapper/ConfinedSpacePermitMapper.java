package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.ConfinedSpacePermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.service.dto.ConfinedSpacePermitDTO;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ConfinedSpacePermit} and its DTO {@link ConfinedSpacePermitDTO}.
 */
@Mapper(componentModel = "spring")
public interface ConfinedSpacePermitMapper extends EntityMapper<ConfinedSpacePermitDTO, ConfinedSpacePermit> {
    @Mapping(target = "workPermit", source = "workPermit", qualifiedByName = "workPermitPermitNumber")
    ConfinedSpacePermitDTO toDto(ConfinedSpacePermit s);

    @Named("workPermitPermitNumber")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "permitNumber", source = "permitNumber")
    WorkPermitDTO toDtoWorkPermitPermitNumber(WorkPermit workPermit);
}
