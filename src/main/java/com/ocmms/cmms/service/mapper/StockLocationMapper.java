package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.StockLocation;
import com.ocmms.cmms.domain.Warehouse;
import com.ocmms.cmms.service.dto.StockLocationDTO;
import com.ocmms.cmms.service.dto.WarehouseDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link StockLocation} and its DTO {@link StockLocationDTO}.
 */
@Mapper(componentModel = "spring")
public interface StockLocationMapper extends EntityMapper<StockLocationDTO, StockLocation> {
    @Mapping(target = "warehouse", source = "warehouse", qualifiedByName = "warehouseCode")
    StockLocationDTO toDto(StockLocation s);

    @Named("warehouseCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    WarehouseDTO toDtoWarehouseCode(Warehouse warehouse);
}
