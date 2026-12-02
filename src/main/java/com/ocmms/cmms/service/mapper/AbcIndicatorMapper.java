package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.AbcIndicator;
import com.ocmms.cmms.service.dto.AbcIndicatorDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AbcIndicator} and its DTO {@link AbcIndicatorDTO}.
 */
@Mapper(componentModel = "spring")
public interface AbcIndicatorMapper extends EntityMapper<AbcIndicatorDTO, AbcIndicator> {}
