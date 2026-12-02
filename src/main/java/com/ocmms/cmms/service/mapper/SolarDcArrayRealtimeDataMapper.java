package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.SolarDcArray;
import com.ocmms.cmms.domain.SolarDcArrayRealtimeData;
import com.ocmms.cmms.service.dto.SolarDcArrayDTO;
import com.ocmms.cmms.service.dto.SolarDcArrayRealtimeDataDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link SolarDcArrayRealtimeData} and its DTO {@link SolarDcArrayRealtimeDataDTO}.
 */
@Mapper(componentModel = "spring")
public interface SolarDcArrayRealtimeDataMapper extends EntityMapper<SolarDcArrayRealtimeDataDTO, SolarDcArrayRealtimeData> {
    @Mapping(target = "dcArray", source = "dcArray", qualifiedByName = "solarDcArrayArrayCode")
    SolarDcArrayRealtimeDataDTO toDto(SolarDcArrayRealtimeData s);

    @Named("solarDcArrayArrayCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "arrayCode", source = "arrayCode")
    SolarDcArrayDTO toDtoSolarDcArrayArrayCode(SolarDcArray solarDcArray);
}
