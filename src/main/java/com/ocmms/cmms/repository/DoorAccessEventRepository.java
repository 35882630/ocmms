package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.DoorAccessEvent;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DoorAccessEvent entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface DoorAccessEventRepository extends JpaRepository<DoorAccessEvent, Long>, JpaSpecificationExecutor<DoorAccessEvent> {}
