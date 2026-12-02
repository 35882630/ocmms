package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.SolarDcArray;
import com.ocmms.cmms.domain.SolarInverter;
import com.ocmms.cmms.domain.SolarPanelModel;
import com.ocmms.cmms.service.dto.SolarDcArrayDTO;
import com.ocmms.cmms.service.dto.SolarInverterDTO;
import com.ocmms.cmms.service.dto.SolarPanelModelDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link SolarDcArray} and its DTO {@link SolarDcArrayDTO}.
 */
@Mapper(componentModel = "spring")
public interface SolarDcArrayMapper extends EntityMapper<SolarDcArrayDTO, SolarDcArray> {
    @Mapping(target = "inverter", source = "inverter", qualifiedByName = "solarInverterInverterCode")
    @Mapping(target = "panelModel", source = "panelModel", qualifiedByName = "solarPanelModelModelCode")
    SolarDcArrayDTO toDto(SolarDcArray s);

    @Named("solarInverterInverterCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "inverterCode", source = "inverterCode")
    SolarInverterDTO toDtoSolarInverterInverterCode(SolarInverter solarInverter);

    @Named("solarPanelModelModelCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "modelCode", source = "modelCode")
    SolarPanelModelDTO toDtoSolarPanelModelModelCode(SolarPanelModel solarPanelModel);
}
