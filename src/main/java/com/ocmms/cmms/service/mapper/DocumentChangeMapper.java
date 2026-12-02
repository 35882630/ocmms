package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Document;
import com.ocmms.cmms.domain.DocumentChange;
import com.ocmms.cmms.domain.DocumentVersion;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.service.dto.DocumentChangeDTO;
import com.ocmms.cmms.service.dto.DocumentDTO;
import com.ocmms.cmms.service.dto.DocumentVersionDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DocumentChange} and its DTO {@link DocumentChangeDTO}.
 */
@Mapper(componentModel = "spring")
public interface DocumentChangeMapper extends EntityMapper<DocumentChangeDTO, DocumentChange> {
    @Mapping(target = "document", source = "document", qualifiedByName = "documentDocumentCode")
    @Mapping(target = "documentVersion", source = "documentVersion", qualifiedByName = "documentVersionVersionNumber")
    @Mapping(target = "changedBy", source = "changedBy", qualifiedByName = "organizationMemberFullName")
    DocumentChangeDTO toDto(DocumentChange s);

    @Named("documentDocumentCode")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "documentCode", source = "documentCode")
    DocumentDTO toDtoDocumentDocumentCode(Document document);

    @Named("documentVersionVersionNumber")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "versionNumber", source = "versionNumber")
    DocumentVersionDTO toDtoDocumentVersionVersionNumber(DocumentVersion documentVersion);

    @Named("organizationMemberFullName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "fullName", source = "fullName")
    OrganizationMemberDTO toDtoOrganizationMemberFullName(OrganizationMember organizationMember);
}
