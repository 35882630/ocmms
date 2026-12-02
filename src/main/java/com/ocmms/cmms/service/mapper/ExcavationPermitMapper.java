package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.ExcavationPermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.service.dto.ExcavationPermitDTO;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ExcavationPermit} and its DTO {@link ExcavationPermitDTO}.
 */
@Mapper(componentModel = "spring")
public interface ExcavationPermitMapper extends EntityMapper<ExcavationPermitDTO, ExcavationPermit> {
    @Mapping(target = "workPermit", source = "workPermit", qualifiedByName = "workPermitPermitNumber")
    ExcavationPermitDTO toDto(ExcavationPermit s);

    @Named("workPermitPermitNumber")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "permitNumber", source = "permitNumber")
    WorkPermitDTO toDtoWorkPermitPermitNumber(WorkPermit workPermit);
}
