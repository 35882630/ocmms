package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.LotoHazardousPoint;
import com.ocmms.cmms.domain.LotoLabelInformation;
import com.ocmms.cmms.domain.LotoPotentialHazardous;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.service.dto.LotoHazardousPointDTO;
import com.ocmms.cmms.service.dto.LotoLabelInformationDTO;
import com.ocmms.cmms.service.dto.LotoPotentialHazardousDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link LotoHazardousPoint} and its DTO {@link LotoHazardousPointDTO}.
 */
@Mapper(componentModel = "spring")
public interface LotoHazardousPointMapper extends EntityMapper<LotoHazardousPointDTO, LotoHazardousPoint> {
    @Mapping(target = "lotoPotentialHazardous", source = "lotoPotentialHazardous", qualifiedByName = "lotoPotentialHazardousCode")
    @Mapping(target = "developedBy", source = "developedBy", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "reviewedBy", source = "reviewedBy", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "releasedBy", source = "releasedBy", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "lotoLabelInformations", source = "lotoLabelInformations", qualifiedByName = "lotoLabelInformationLotoTagSet")
    LotoHazardousPointDTO toDto(LotoHazardousPoint s);

    @Mapping(target = "removeLotoLabelInformation", ignore = true)
    LotoHazardousPoint toEntity(LotoHazardousPointDTO lotoHazardousPointDTO);

    @Named("lotoPotentialHazardousCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "code", source = "code")
    LotoPotentialHazardousDTO toDtoLotoPotentialHazardousCode(LotoPotentialHazardous lotoPotentialHazardous);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("lotoLabelInformationLotoTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "lotoTag", source = "lotoTag")
    LotoLabelInformationDTO toDtoLotoLabelInformationLotoTag(LotoLabelInformation lotoLabelInformation);

    @Named("lotoLabelInformationLotoTagSet")
    default Set<LotoLabelInformationDTO> toDtoLotoLabelInformationLotoTagSet(Set<LotoLabelInformation> lotoLabelInformation) {
        return lotoLabelInformation.stream().map(this::toDtoLotoLabelInformationLotoTag).collect(Collectors.toSet());
    }
}
