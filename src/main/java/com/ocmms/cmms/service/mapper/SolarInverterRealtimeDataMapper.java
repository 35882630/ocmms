package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.SolarInverter;
import com.ocmms.cmms.domain.SolarInverterRealtimeData;
import com.ocmms.cmms.service.dto.SolarInverterDTO;
import com.ocmms.cmms.service.dto.SolarInverterRealtimeDataDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link SolarInverterRealtimeData} and its DTO {@link SolarInverterRealtimeDataDTO}.
 */
@Mapper(componentModel = "spring")
public interface SolarInverterRealtimeDataMapper extends EntityMapper<SolarInverterRealtimeDataDTO, SolarInverterRealtimeData> {
    @Mapping(target = "inverter", source = "inverter", qualifiedByName = "solarInverterInverterCode")
    SolarInverterRealtimeDataDTO toDto(SolarInverterRealtimeData s);

    @Named("solarInverterInverterCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "inverterCode", source = "inverterCode")
    SolarInverterDTO toDtoSolarInverterInverterCode(SolarInverter solarInverter);
}
