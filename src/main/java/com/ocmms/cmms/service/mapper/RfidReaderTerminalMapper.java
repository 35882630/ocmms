package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.RfidReaderTerminal;
import com.ocmms.cmms.domain.Warehouse;
import com.ocmms.cmms.service.dto.FunctionalLocationDTO;
import com.ocmms.cmms.service.dto.RfidReaderTerminalDTO;
import com.ocmms.cmms.service.dto.WarehouseDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RfidReaderTerminal} and its DTO {@link RfidReaderTerminalDTO}.
 */
@Mapper(componentModel = "spring")
public interface RfidReaderTerminalMapper extends EntityMapper<RfidReaderTerminalDTO, RfidReaderTerminal> {
    @Mapping(target = "warehouse", source = "warehouse", qualifiedByName = "warehouseCode")
    @Mapping(target = "functionalLocation", source = "functionalLocation", qualifiedByName = "functionalLocationTag")
    RfidReaderTerminalDTO toDto(RfidReaderTerminal s);

    @Named("warehouseCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    WarehouseDTO toDtoWarehouseCode(Warehouse warehouse);

    @Named("functionalLocationTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tag", source = "tag")
    FunctionalLocationDTO toDtoFunctionalLocationTag(FunctionalLocation functionalLocation);
}
