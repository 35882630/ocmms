package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OtDevice;
import com.ocmms.cmms.service.dto.OtDeviceDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link OtDevice} and its DTO {@link OtDeviceDTO}.
 */
@Mapper(componentModel = "spring")
public interface OtDeviceMapper extends EntityMapper<OtDeviceDTO, OtDevice> {}
