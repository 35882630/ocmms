package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.SolarPowerStation;
import com.ocmms.cmms.service.dto.SolarPowerStationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link SolarPowerStation} and its DTO {@link SolarPowerStationDTO}.
 */
@Mapper(componentModel = "spring")
public interface SolarPowerStationMapper extends EntityMapper<SolarPowerStationDTO, SolarPowerStation> {}
