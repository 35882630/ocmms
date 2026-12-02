package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.InstockType;
import com.ocmms.cmms.service.dto.InstockTypeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link InstockType} and its DTO {@link InstockTypeDTO}.
 */
@Mapper(componentModel = "spring")
public interface InstockTypeMapper extends EntityMapper<InstockTypeDTO, InstockType> {}
