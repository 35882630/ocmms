package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.Document;
import com.ocmms.cmms.domain.DocumentAccess;
import com.ocmms.cmms.domain.OrganizationMember;
import com.ocmms.cmms.service.dto.DocumentAccessDTO;
import com.ocmms.cmms.service.dto.DocumentDTO;
import com.ocmms.cmms.service.dto.OrganizationMemberDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link DocumentAccess} and its DTO {@link DocumentAccessDTO}.
 */
@Mapper(componentModel = "spring")
public interface DocumentAccessMapper extends EntityMapper<DocumentAccessDTO, DocumentAccess> {
    @Mapping(target = "document", source = "document", qualifiedByName = "documentTitle")
    @Mapping(target = "member", source = "member", qualifiedByName = "organizationMemberFullName")
    @Mapping(target = "grantedBy", source = "grantedBy", qualifiedByName = "organizationMemberFullName")
    DocumentAccessDTO toDto(DocumentAccess s);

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
