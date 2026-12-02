package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.PurchaseRequestCategory;
import com.ocmms.cmms.service.dto.PurchaseRequestCategoryDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link PurchaseRequestCategory} and its DTO {@link PurchaseRequestCategoryDTO}.
 */
@Mapper(componentModel = "spring")
public interface PurchaseRequestCategoryMapper extends EntityMapper<PurchaseRequestCategoryDTO, PurchaseRequestCategory> {}
