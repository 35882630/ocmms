package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.AccessMember;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AccessMember entity.
 */
@SuppressWarnings("unused")
@Repository
public interface AccessMemberRepository extends JpaRepository<AccessMember, Long>, JpaSpecificationExecutor<AccessMember> {}
