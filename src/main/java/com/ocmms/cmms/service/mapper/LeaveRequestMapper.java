package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.LeaveRequest;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.service.dto.LeaveRequestDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link LeaveRequest} and its DTO {@link LeaveRequestDTO}.
 */
@Mapper(componentModel = "spring")
public interface LeaveRequestMapper extends EntityMapper<LeaveRequestDTO, LeaveRequest> {
    @Mapping(target = "requestor", source = "requestor", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "approver", source = "approver", qualifiedByName = "organizationMemberFullName")
    LeaveRequestDTO toDto(LeaveRequest s);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}
