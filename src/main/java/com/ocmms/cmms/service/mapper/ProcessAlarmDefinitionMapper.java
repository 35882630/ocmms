package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.OtDevice;
import com.ocmms.cmms.domain.ProcessAlarmDefinition;
import com.ocmms.cmms.service.dto.EquipmentDTO;
import com.ocmms.cmms.service.dto.OtDeviceDTO;
import com.ocmms.cmms.service.dto.ProcessAlarmDefinitionDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ProcessAlarmDefinition} and its DTO {@link ProcessAlarmDefinitionDTO}.
 */
@Mapper(componentModel = "spring")
public interface ProcessAlarmDefinitionMapper extends EntityMapper<ProcessAlarmDefinitionDTO, ProcessAlarmDefinition> {
    @Mapping(target = "otDevice", source = "otDevice", qualifiedByName = "otDeviceName")
    @Mapping(target = "equipment", source = "equipment", qualifiedByName = "equipmentTag")
    ProcessAlarmDefinitionDTO toDto(ProcessAlarmDefinition s);

    @Named("otDeviceName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    OtDeviceDTO toDtoOtDeviceName(OtDevice otDevice);

    @Named("equipmentTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tag", source = "tag")
    EquipmentDTO toDtoEquipmentTag(Equipment equipment);
}
