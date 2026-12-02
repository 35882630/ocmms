package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.AccessControlDoor;
import com.ocmms.cmms.service.dto.AccessControlDoorDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AccessControlDoor} and its DTO {@link AccessControlDoorDTO}.
 */
@Mapper(componentModel = "spring")
public interface AccessControlDoorMapper extends EntityMapper<AccessControlDoorDTO, AccessControlDoor> {}
