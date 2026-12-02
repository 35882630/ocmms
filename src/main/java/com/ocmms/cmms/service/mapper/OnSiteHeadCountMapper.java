package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OnSiteHeadCount;
import com.ocmms.cmms.service.dto.OnSiteHeadCountDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link OnSiteHeadCount} and its DTO {@link OnSiteHeadCountDTO}.
 */
@Mapper(componentModel = "spring")
public interface OnSiteHeadCountMapper extends EntityMapper<OnSiteHeadCountDTO, OnSiteHeadCount> {}
