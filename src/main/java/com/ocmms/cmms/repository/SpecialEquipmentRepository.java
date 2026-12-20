package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.SpecialEquipment;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the SpecialEquipment entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface SpecialEquipmentRepository extends JpaRepository<SpecialEquipment, Long>, JpaSpecificationExecutor<SpecialEquipment> {}
