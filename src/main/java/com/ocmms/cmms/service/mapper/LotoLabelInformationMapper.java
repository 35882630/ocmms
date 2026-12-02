package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.LotoGeneralInformation;
import com.ocmms.cmms.domain.LotoHazardousPoint;
import com.ocmms.cmms.domain.LotoLabelInformation;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.service.dto.LotoGeneralInformationDTO;
import com.ocmms.cmms.service.dto.LotoHazardousPointDTO;
import com.ocmms.cmms.service.dto.LotoLabelInformationDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link LotoLabelInformation} and its DTO {@link LotoLabelInformationDTO}.
 */
@Mapper(componentModel = "spring")
public interface LotoLabelInformationMapper extends EntityMapper<LotoLabelInformationDTO, LotoLabelInformation> {
    @Mapping(target = "developedBy", source = "developedBy", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "reviewedBy", source = "reviewedBy", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "releasedBy", source = "releasedBy", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "lotoGeneralInformation", source = "lotoGeneralInformation", qualifiedByName = "lotoGeneralInformationTitle")
    @Mapping(target = "lotoHazardousPoints", source = "lotoHazardousPoints", qualifiedByName = "lotoHazardousPointIdSet")
    LotoLabelInformationDTO toDto(LotoLabelInformation s);

    @Mapping(target = "lotoHazardousPoints", ignore = true)
    @Mapping(target = "removeLotoHazardousPoint", ignore = true)
    LotoLabelInformation toEntity(LotoLabelInformationDTO lotoLabelInformationDTO);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("lotoGeneralInformationTitle")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "title", source = "title")
    LotoGeneralInformationDTO toDtoLotoGeneralInformationTitle(LotoGeneralInformation lotoGeneralInformation);

    @Named("lotoHazardousPointId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    LotoHazardousPointDTO toDtoLotoHazardousPointId(LotoHazardousPoint lotoHazardousPoint);

    @Named("lotoHazardousPointIdSet")
    default Set<LotoHazardousPointDTO> toDtoLotoHazardousPointIdSet(Set<LotoHazardousPoint> lotoHazardousPoint) {
        return lotoHazardousPoint.stream().map(this::toDtoLotoHazardousPointId).collect(Collectors.toSet());
    }
}
