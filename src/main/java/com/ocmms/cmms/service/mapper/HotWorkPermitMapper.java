package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.HotWorkPermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.service.dto.HotWorkPermitDTO;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link HotWorkPermit} and its DTO {@link HotWorkPermitDTO}.
 */
@Mapper(componentModel = "spring")
public interface HotWorkPermitMapper extends EntityMapper<HotWorkPermitDTO, HotWorkPermit> {
    @Mapping(target = "workPermit", source = "workPermit", qualifiedByName = "workPermitPermitNumber")
    HotWorkPermitDTO toDto(HotWorkPermit s);

    @Named("workPermitPermitNumber")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "permitNumber", source = "permitNumber")
    WorkPermitDTO toDtoWorkPermitPermitNumber(WorkPermit workPermit);
}
