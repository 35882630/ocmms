package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.AccessControlDoor;
import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.RfidReadRecord;
import com.ocmms.cmms.domain.RfidReaderTerminal;
import com.ocmms.cmms.domain.RfidTag;
import com.ocmms.cmms.domain.Warehouse;
import com.ocmms.cmms.service.dto.AccessControlDoorDTO;
import com.ocmms.cmms.service.dto.EquipmentDTO;
import com.ocmms.cmms.service.dto.FunctionalLocationDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.RfidReadRecordDTO;
import com.ocmms.cmms.service.dto.RfidReaderTerminalDTO;
import com.ocmms.cmms.service.dto.RfidTagDTO;
import com.ocmms.cmms.service.dto.WarehouseDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RfidReadRecord} and its DTO {@link RfidReadRecordDTO}.
 */
@Mapper(componentModel = "spring")
public interface RfidReadRecordMapper extends EntityMapper<RfidReadRecordDTO, RfidReadRecord> {
    @Mapping(target = "rfidTag", source = "rfidTag", qualifiedByName = "rfidTagTagUid")
    @Mapping(target = "functionalLocationAtRead", source = "functionalLocationAtRead", qualifiedByName = "functionalLocationTag")
    @Mapping(target = "warehouseAtRead", source = "warehouseAtRead", qualifiedByName = "warehouseCode")
    @Mapping(target = "terminal", source = "terminal", qualifiedByName = "rfidReaderTerminalTerminalCode")
    @Mapping(target = "equipment", source = "equipment", qualifiedByName = "equipmentTag")
    @Mapping(target = "member", source = "member", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "accessControlDoor", source = "accessControlDoor", qualifiedByName = "accessControlDoorDoorName")
    RfidReadRecordDTO toDto(RfidReadRecord s);

    @Named("rfidTagTagUid")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tagUid", source = "tagUid")
    RfidTagDTO toDtoRfidTagTagUid(RfidTag rfidTag);

    @Named("functionalLocationTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tag", source = "tag")
    FunctionalLocationDTO toDtoFunctionalLocationTag(FunctionalLocation functionalLocation);

    @Named("warehouseCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    WarehouseDTO toDtoWarehouseCode(Warehouse warehouse);

    @Named("rfidReaderTerminalTerminalCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "terminalCode", source = "terminalCode")
    RfidReaderTerminalDTO toDtoRfidReaderTerminalTerminalCode(RfidReaderTerminal rfidReaderTerminal);

    @Named("equipmentTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tag", source = "tag")
    EquipmentDTO toDtoEquipmentTag(Equipment equipment);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("accessControlDoorDoorName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "doorName", source = "doorName")
    AccessControlDoorDTO toDtoAccessControlDoorDoorName(AccessControlDoor accessControlDoor);
}
