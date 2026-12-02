package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.LowTemperatureWorkPermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.service.dto.LowTemperatureWorkPermitDTO;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link LowTemperatureWorkPermit} and its DTO {@link LowTemperatureWorkPermitDTO}.
 */
@Mapper(componentModel = "spring")
public interface LowTemperatureWorkPermitMapper extends EntityMapper<LowTemperatureWorkPermitDTO, LowTemperatureWorkPermit> {
    @Mapping(target = "workPermit", source = "workPermit", qualifiedByName = "workPermitPermitNumber")
    LowTemperatureWorkPermitDTO toDto(LowTemperatureWorkPermit s);

    @Named("workPermitPermitNumber")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "permitNumber", source = "permitNumber")
    WorkPermitDTO toDtoWorkPermitPermitNumber(WorkPermit workPermit);
}
