package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.EquipmentStatus;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the EquipmentStatus entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface EquipmentStatusRepository extends JpaRepository<EquipmentStatus, Long>, JpaSpecificationExecutor<EquipmentStatus> {}
