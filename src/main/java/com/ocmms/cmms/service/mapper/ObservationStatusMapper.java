package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.ObservationStatus;
import com.ocmms.cmms.service.dto.ObservationStatusDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ObservationStatus} and its DTO {@link ObservationStatusDTO}.
 */
@Mapper(componentModel = "spring")
public interface ObservationStatusMapper extends EntityMapper<ObservationStatusDTO, ObservationStatus> {}
