package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Organization;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.RewardRecognition;
import com.ocmms.cmms.service.dto.OrganizationDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.RewardRecognitionDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link RewardRecognition} and its DTO {@link RewardRecognitionDTO}.
 */
@Mapper(componentModel = "spring")
public interface RewardRecognitionMapper extends EntityMapper<RewardRecognitionDTO, RewardRecognition> {
    @Mapping(target = "member", source = "member", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "release", source = "release", qualifiedByName = "organizationDescription")
    RewardRecognitionDTO toDto(RewardRecognition s);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("organizationDescription")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "description", source = "description")
    OrganizationDTO toDtoOrganizationDescription(Organization organization);
}
