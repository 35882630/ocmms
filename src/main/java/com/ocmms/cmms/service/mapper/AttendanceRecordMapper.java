package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.AttendanceRecord;
import com.ocmms.cmms.domain.LeaveRequest;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.RfidReadRecord;
import com.ocmms.cmms.domain.ShiftAssignment;
import com.ocmms.cmms.service.dto.AttendanceRecordDTO;
import com.ocmms.cmms.service.dto.LeaveRequestDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.RfidReadRecordDTO;
import com.ocmms.cmms.service.dto.ShiftAssignmentDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AttendanceRecord} and its DTO {@link AttendanceRecordDTO}.
 */
@Mapper(componentModel = "spring")
public interface AttendanceRecordMapper extends EntityMapper<AttendanceRecordDTO, AttendanceRecord> {
    @Mapping(target = "member", source = "member", qualifiedByName = "organizationMemberPersonnelId")
    @Mapping(target = "shiftAssignment", source = "shiftAssignment", qualifiedByName = "shiftAssignmentAssignmentCode")
    @Mapping(target = "leaveRequest", source = "leaveRequest", qualifiedByName = "leaveRequestRequestCode")
    @Mapping(target = "checkInRead", source = "checkInRead", qualifiedByName = "rfidReadRecordReadAt")
    @Mapping(target = "checkOutRead", source = "checkOutRead", qualifiedByName = "rfidReadRecordReadAt")
    AttendanceRecordDTO toDto(AttendanceRecord s);

    @Named("organizationMemberPersonnelId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "personnelId", source = "personnelId")
    OrganizationMemberDTO toDtoOrganizationMemberPersonnelId(OrganizationMember organizationMember);

    @Named("shiftAssignmentAssignmentCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "assignmentCode", source = "assignmentCode")
    ShiftAssignmentDTO toDtoShiftAssignmentAssignmentCode(ShiftAssignment shiftAssignment);

    @Named("leaveRequestRequestCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "requestCode", source = "requestCode")
    LeaveRequestDTO toDtoLeaveRequestRequestCode(LeaveRequest leaveRequest);

    @Named("rfidReadRecordReadAt")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "readAt", source = "readAt")
    RfidReadRecordDTO toDtoRfidReadRecordReadAt(RfidReadRecord rfidReadRecord);
}
