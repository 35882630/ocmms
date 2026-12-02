package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.ArtemisConfiguration;
import com.ocmms.cmms.service.dto.ArtemisConfigurationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ArtemisConfiguration} and its DTO {@link ArtemisConfigurationDTO}.
 */
@Mapper(componentModel = "spring")
public interface ArtemisConfigurationMapper extends EntityMapper<ArtemisConfigurationDTO, ArtemisConfiguration> {}
