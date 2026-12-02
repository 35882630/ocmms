package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.ProductionShiftSchedule;
import com.ocmms.cmms.domain.ShiftAssignment;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.ProductionShiftScheduleDTO;
import com.ocmms.cmms.service.dto.ShiftAssignmentDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ShiftAssignment} and its DTO {@link ShiftAssignmentDTO}.
 */
@Mapper(componentModel = "spring")
public interface ShiftAssignmentMapper extends EntityMapper<ShiftAssignmentDTO, ShiftAssignment> {
    @Mapping(target = "schedule", source = "schedule", qualifiedByName = "productionShiftScheduleScheduleCode")
    @Mapping(target = "member", source = "member", qualifiedByName = "organizationMemberPersonnelId")
    ShiftAssignmentDTO toDto(ShiftAssignment s);

    @Named("productionShiftScheduleScheduleCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "scheduleCode", source = "scheduleCode")
    ProductionShiftScheduleDTO toDtoProductionShiftScheduleScheduleCode(ProductionShiftSchedule productionShiftSchedule);

    @Named("organizationMemberPersonnelId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "personnelId", source = "personnelId")
    OrganizationMemberDTO toDtoOrganizationMemberPersonnelId(OrganizationMember organizationMember);
}
