package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.SolarGenerationHistory;
import com.ocmms.cmms.domain.SolarInverter;
import com.ocmms.cmms.service.dto.SolarGenerationHistoryDTO;
import com.ocmms.cmms.service.dto.SolarInverterDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link SolarGenerationHistory} and its DTO {@link SolarGenerationHistoryDTO}.
 */
@Mapper(componentModel = "spring")
public interface SolarGenerationHistoryMapper extends EntityMapper<SolarGenerationHistoryDTO, SolarGenerationHistory> {
    @Mapping(target = "inverter", source = "inverter", qualifiedByName = "solarInverterInverterCode")
    SolarGenerationHistoryDTO toDto(SolarGenerationHistory s);

    @Named("solarInverterInverterCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "inverterCode", source = "inverterCode")
    SolarInverterDTO toDtoSolarInverterInverterCode(SolarInverter solarInverter);
}
