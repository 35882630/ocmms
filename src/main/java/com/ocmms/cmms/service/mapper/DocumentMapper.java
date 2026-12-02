package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Document;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.domain.WorkPermit;
import com.ocmms.cmms.service.dto.DocumentDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import com.ocmms.cmms.service.dto.WorkPermitDTO;
import java.util.Set;
import java.util.stream.Collectors;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link Document} and its DTO {@link DocumentDTO}.
 */
@Mapper(componentModel = "spring")
public interface DocumentMapper extends EntityMapper<DocumentDTO, Document> {
    @Mapping(target = "parent", source = "parent", qualifiedByName = "documentTitle")
    @Mapping(target = "owner", source = "owner", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "workPermits", source = "workPermits", qualifiedByName = "workPermitIdSet")
    DocumentDTO toDto(Document s);

    @Mapping(target = "workPermits", ignore = true)
    @Mapping(target = "removeWorkPermit", ignore = true)
    Document toEntity(DocumentDTO documentDTO);

    @Named("documentTitle")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "title", source = "title")
    DocumentDTO toDtoDocumentTitle(Document document);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);

    @Named("workPermitId")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    WorkPermitDTO toDtoWorkPermitId(WorkPermit workPermit);

    @Named("workPermitIdSet")
    default Set<WorkPermitDTO> toDtoWorkPermitIdSet(Set<WorkPermit> workPermit) {
        return workPermit.stream().map(this::toDtoWorkPermitId).collect(Collectors.toSet());
    }
}
