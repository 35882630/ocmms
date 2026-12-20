package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.EquipmentCategory;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the EquipmentCategory entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface EquipmentCategoryRepository extends JpaRepository<EquipmentCategory, Long>, JpaSpecificationExecutor<EquipmentCategory> {}
