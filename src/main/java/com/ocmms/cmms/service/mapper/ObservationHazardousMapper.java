package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.AbcIndicator;
import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.ObservationHazardous;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.service.dto.AbcIndicatorDTO;
import com.ocmms.cmms.service.dto.EquipmentDTO;
import com.ocmms.cmms.service.dto.FunctionalLocationDTO;
import com.ocmms.cmms.service.dto.ObservationHazardousDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link ObservationHazardous} and its DTO {@link ObservationHazardousDTO}.
 */
@Mapper(componentModel = "spring")
public interface ObservationHazardousMapper extends EntityMapper<ObservationHazardousDTO, ObservationHazardous> {
    @Mapping(target = "submitter", source = "submitter", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "owner", source = "owner", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "functionalLocation", source = "functionalLocation", qualifiedByName = "functionalLocationTag")
    @Mapping(target = "equipment", source = "equipment", qualifiedByName = "equipmentTag")
    @Mapping(target = "abcIndicator", source = "abcIndicator", qualifiedByName = "abcIndicatorRiskLevel")
    ObservationHazardousDTO toDto(ObservationHazardous s);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("functionalLocationTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tag", source = "tag")
    FunctionalLocationDTO toDtoFunctionalLocationTag(FunctionalLocation functionalLocation);

    @Named("equipmentTag")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "tag", source = "tag")
    EquipmentDTO toDtoEquipmentTag(Equipment equipment);

    @Named("abcIndicatorRiskLevel")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "riskLevel", source = "riskLevel")
    AbcIndicatorDTO toDtoAbcIndicatorRiskLevel(AbcIndicator abcIndicator);
}
