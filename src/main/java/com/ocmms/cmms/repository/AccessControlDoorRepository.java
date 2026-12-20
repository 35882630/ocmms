package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.AccessControlDoor;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AccessControlDoor entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface AccessControlDoorRepository extends JpaRepository<AccessControlDoor, Long>, JpaSpecificationExecutor<AccessControlDoor> {}
