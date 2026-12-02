package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Document;
import com.ocmms.cmms.domain.Equipment;
import com.ocmms.cmms.domain.FunctionalLocation;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.service.dto.DocumentDTO;
import com.ocmms.cmms.service.dto.EquipmentDTO;
import com.ocmms.cmms.service.dto.FunctionalLocationDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link WorkPermit} and its DTO {@link WorkPermitDTO}.
 */
@Mapper(componentModel = "spring")
public interface WorkPermitMapper extends EntityMapper<WorkPermitDTO, WorkPermit> {
    @Mapping(target = "requester", source = "requester", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "functionalLocation", source = "functionalLocation", qualifiedByName = "functionalLocationTag")
    @Mapping(target = "equipment", source = "equipment", qualifiedByName = "equipmentTag")
    @Mapping(target = "supportingDocumentses", source = "supportingDocumentses", qualifiedByName = "documentTitleSet")
    WorkPermitDTO toDto(WorkPermit s);

    @Mapping(target = "removeSupportingDocuments", ignore = true)
    WorkPermit toEntity(WorkPermitDTO workPermitDTO);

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

    @Named("documentTitle")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "title", source = "title")
    DocumentDTO toDtoDocumentTitle(Document document);

    @Named("documentTitleSet")
    default Set<DocumentDTO> toDtoDocumentTitleSet(Set<Document> document) {
        return document.stream().map(this::toDtoDocumentTitle).collect(Collectors.toSet());
    }
}
