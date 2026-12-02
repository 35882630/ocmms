package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.SolarPanelModel;
import com.ocmms.cmms.service.dto.SolarPanelModelDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link SolarPanelModel} and its DTO {@link SolarPanelModelDTO}.
 */
@Mapper(componentModel = "spring")
public interface SolarPanelModelMapper extends EntityMapper<SolarPanelModelDTO, SolarPanelModel> {}
