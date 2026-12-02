package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Document;
import com.ocmms.cmms.domain.DocumentVersion;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.service.dto.DocumentDTO;
import com.ocmms.cmms.service.dto.DocumentVersionDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DocumentVersion} and its DTO {@link DocumentVersionDTO}.
 */
@Mapper(componentModel = "spring")
public interface DocumentVersionMapper extends EntityMapper<DocumentVersionDTO, DocumentVersion> {
    @Mapping(target = "document", source = "document", qualifiedByName = "documentTitle")
    @Mapping(target = "uploadedBy", source = "uploadedBy", qualifiedByName = "organizationMemberFullName")
    DocumentVersionDTO toDto(DocumentVersion s);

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
}
