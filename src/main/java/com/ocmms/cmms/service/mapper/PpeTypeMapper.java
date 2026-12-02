package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.PpeType;
import com.ocmms.cmms.service.dto.PpeTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link PpeType} and its DTO {@link PpeTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface PpeTypeMapper extends EntityMapper<PpeTypeDTO, PpeType> {}
