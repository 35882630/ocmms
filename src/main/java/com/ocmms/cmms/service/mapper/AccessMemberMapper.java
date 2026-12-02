package com.ocmms.cmms.service.mapper;

import com.ocmms.cmms.domain.AccessMember;
import com.ocmms.cmms.service.dto.AccessMemberDTO;
import org.mapstruct.*;

/**
 * Mapper for the entity {@link AccessMember} and its DTO {@link AccessMemberDTO}.
 */
@Mapper(componentModel = "spring")
public interface AccessMemberMapper extends EntityMapper<AccessMemberDTO, AccessMember> {}
