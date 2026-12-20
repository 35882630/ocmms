package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.MaterialInventoryCount;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.service.dto.MaterialInventoryCountDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link MaterialInventoryCount} and its DTO {@link MaterialInventoryCountDTO}.
 */
@Mapper(componentModel = "spring")
public interface MaterialInventoryCountMapper extends EntityMapper<MaterialInventoryCountDTO, MaterialInventoryCount> {
    @Mapping(target = "coordinator", source = "coordinator", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "approvedBy", source = "approvedBy", qualifiedByName = "organizationMemberFullName")
    MaterialInventoryCountDTO toDto(MaterialInventoryCount s);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}
