package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.PurchaseRequestPriority;
import com.ocmms.cmms.service.dto.PurchaseRequestPriorityDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link PurchaseRequestPriority} and its DTO {@link PurchaseRequestPriorityDTO}.
 */
@Mapper(componentModel = "spring")
public interface PurchaseRequestPriorityMapper extends EntityMapper<PurchaseRequestPriorityDTO, PurchaseRequestPriority> {}
