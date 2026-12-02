package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.LotoPotentialHazardous;
import com.ocmms.cmms.service.dto.LotoPotentialHazardousDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link LotoPotentialHazardous} and its DTO {@link LotoPotentialHazardousDTO}.
 */
@Mapper(componentModel = "spring")
public interface LotoPotentialHazardousMapper extends EntityMapper<LotoPotentialHazardousDTO, LotoPotentialHazardous> {}
