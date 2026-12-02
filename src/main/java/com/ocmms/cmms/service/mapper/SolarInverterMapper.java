package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.SolarInverter;
import com.ocmms.cmms.domain.SolarPowerStation;
import com.ocmms.cmms.service.dto.SolarInverterDTO;
import com.ocmms.cmms.service.dto.SolarPowerStationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link SolarInverter} and its DTO {@link SolarInverterDTO}.
 */
@Mapper(componentModel = "spring")
public interface SolarInverterMapper extends EntityMapper<SolarInverterDTO, SolarInverter> {
    @Mapping(target = "station", source = "station", qualifiedByName = "solarPowerStationStationCode")
    SolarInverterDTO toDto(SolarInverter s);

    @Named("solarPowerStationStationCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "stationCode", source = "stationCode")
    SolarPowerStationDTO toDtoSolarPowerStationStationCode(SolarPowerStation solarPowerStation);
}
