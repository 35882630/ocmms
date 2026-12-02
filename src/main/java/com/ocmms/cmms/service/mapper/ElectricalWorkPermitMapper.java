package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.ElectricalWorkPermit;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.service.dto.ElectricalWorkPermitDTO;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ElectricalWorkPermit} and its DTO {@link ElectricalWorkPermitDTO}.
 */
@Mapper(componentModel = "spring")
public interface ElectricalWorkPermitMapper extends EntityMapper<ElectricalWorkPermitDTO, ElectricalWorkPermit> {
    @Mapping(target = "workPermit", source = "workPermit", qualifiedByName = "workPermitPermitNumber")
    ElectricalWorkPermitDTO toDto(ElectricalWorkPermit s);

    @Named("workPermitPermitNumber")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "permitNumber", source = "permitNumber")
    WorkPermitDTO toDtoWorkPermitPermitNumber(WorkPermit workPermit);
}
