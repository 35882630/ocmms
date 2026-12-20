package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.AccessMember;
import com.ocmms.cmms.domain.VisitorRegistration;
import com.ocmms.cmms.service.dto.AccessMemberDTO;
import com.ocmms.cmms.service.dto.VisitorRegistrationDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link VisitorRegistration} and its DTO {@link VisitorRegistrationDTO}.
 */
@Mapper(componentModel = "spring")
public interface VisitorRegistrationMapper extends EntityMapper<VisitorRegistrationDTO, VisitorRegistration> {
    @Mapping(target = "baggeNumber", source = "baggeNumber", qualifiedByName = "accessMemberPersonName")
    @Mapping(target = "host", source = "host", qualifiedByName = "accessMemberPersonName")
    VisitorRegistrationDTO toDto(VisitorRegistration s);

    @Named("accessMemberPersonName")
    @BeanMapping(ignoreByDefault = true)
    @Mapping(target = "id", source = "id")
    @Mapping(target = "personName", source = "personName")
    AccessMemberDTO toDtoAccessMemberPersonName(AccessMember accessMember);
}
