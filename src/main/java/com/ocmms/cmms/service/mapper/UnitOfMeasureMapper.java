package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.service.dto.UnitOfMeasureDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link UnitOfMeasure} and its DTO {@link UnitOfMeasureDTO}.
 */
@Mapper(componentModel = "spring")
public interface UnitOfMeasureMapper extends EntityMapper<UnitOfMeasureDTO, UnitOfMeasure> {}
