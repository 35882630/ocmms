package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.RadiationWorkPermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.service.dto.RadiationWorkPermitDTO;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RadiationWorkPermit} and its DTO {@link RadiationWorkPermitDTO}.
 */
@Mapper(componentModel = "spring")
public interface RadiationWorkPermitMapper extends EntityMapper<RadiationWorkPermitDTO, RadiationWorkPermit> {
    @Mapping(target = "workPermit", source = "workPermit", qualifiedByName = "workPermitPermitNumber")
    RadiationWorkPermitDTO toDto(RadiationWorkPermit s);

    @Named("workPermitPermitNumber")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "permitNumber", source = "permitNumber")
    WorkPermitDTO toDtoWorkPermitPermitNumber(WorkPermit workPermit);
}
