package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OtDataSource;
import com.ocmms.cmms.domain.OtTagConfiguration;
import com.ocmms.cmms.service.dto.OtDataSourceDTO;
import com.ocmms.cmms.service.dto.OtTagConfigurationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link OtTagConfiguration} and its DTO {@link OtTagConfigurationDTO}.
 */
@Mapper(componentModel = "spring")
public interface OtTagConfigurationMapper extends EntityMapper<OtTagConfigurationDTO, OtTagConfiguration> {
    @Mapping(target = "dataSource", source = "dataSource", qualifiedByName = "otDataSourceName")
    OtTagConfigurationDTO toDto(OtTagConfiguration s);

    @Named("otDataSourceName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "name", source = "name")
    OtDataSourceDTO toDtoOtDataSourceName(OtDataSource otDataSource);
}
