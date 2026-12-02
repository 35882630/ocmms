package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.WorkAtHeightPermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.service.dto.WorkAtHeightPermitDTO;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link WorkAtHeightPermit} and its DTO {@link WorkAtHeightPermitDTO}.
 */
@Mapper(componentModel = "spring")
public interface WorkAtHeightPermitMapper extends EntityMapper<WorkAtHeightPermitDTO, WorkAtHeightPermit> {
    @Mapping(target = "workPermit", source = "workPermit", qualifiedByName = "workPermitPermitNumber")
    WorkAtHeightPermitDTO toDto(WorkAtHeightPermit s);

    @Named("workPermitPermitNumber")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "permitNumber", source = "permitNumber")
    WorkPermitDTO toDtoWorkPermitPermitNumber(WorkPermit workPermit);
}
