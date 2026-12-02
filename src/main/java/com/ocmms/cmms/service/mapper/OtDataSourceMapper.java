package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OtDataSource;
import com.ocmms.cmms.domain.OtDevice;
import com.ocmms.cmms.service.dto.OtDataSourceDTO;
import com.ocmms.cmms.service.dto.OtDeviceDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link OtDataSource} and its DTO {@link OtDataSourceDTO}.
 */
@Mapper(componentModel = "spring")
public interface OtDataSourceMapper extends EntityMapper<OtDataSourceDTO, OtDataSource> {
    @Mapping(target = "otDevice", source = "otDevice", qualifiedByName = "otDeviceName")
    OtDataSourceDTO toDto(OtDataSource s);

    @Named("otDeviceName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    OtDeviceDTO toDtoOtDeviceName(OtDevice otDevice);
}
