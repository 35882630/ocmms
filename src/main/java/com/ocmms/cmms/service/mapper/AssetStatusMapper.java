package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.AssetStatus;
import com.ocmms.cmms.service.dto.AssetStatusDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AssetStatus} and its DTO {@link AssetStatusDTO}.
 */
@Mapper(componentModel = "spring")
public interface AssetStatusMapper extends EntityMapper<AssetStatusDTO, AssetStatus> {}
