package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.SolarDcArray;
import com.ocmms.cmms.domain.SolarFaultDiagnosis;
import com.ocmms.cmms.domain.SolarInverter;
import com.ocmms.cmms.service.dto.SolarDcArrayDTO;
import com.ocmms.cmms.service.dto.SolarFaultDiagnosisDTO;
import com.ocmms.cmms.service.dto.SolarInverterDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link SolarFaultDiagnosis} and its DTO {@link SolarFaultDiagnosisDTO}.
 */
@Mapper(componentModel = "spring")
public interface SolarFaultDiagnosisMapper extends EntityMapper<SolarFaultDiagnosisDTO, SolarFaultDiagnosis> {
    @Mapping(target = "inverter", source = "inverter", qualifiedByName = "solarInverterInverterCode")
    @Mapping(target = "dcArray", source = "dcArray", qualifiedByName = "solarDcArrayArrayCode")
    SolarFaultDiagnosisDTO toDto(SolarFaultDiagnosis s);

    @Named("solarInverterInverterCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "inverterCode", source = "inverterCode")
    SolarInverterDTO toDtoSolarInverterInverterCode(SolarInverter solarInverter);

    @Named("solarDcArrayArrayCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "arrayCode", source = "arrayCode")
    SolarDcArrayDTO toDtoSolarDcArrayArrayCode(SolarDcArray solarDcArray);
}
