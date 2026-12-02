package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.UnspscCode;
import com.ocmms.cmms.service.dto.UnspscCodeDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link UnspscCode} and its DTO {@link UnspscCodeDTO}.
 */
@Mapper(componentModel = "spring")
public interface UnspscCodeMapper extends EntityMapper<UnspscCodeDTO, UnspscCode> {}
