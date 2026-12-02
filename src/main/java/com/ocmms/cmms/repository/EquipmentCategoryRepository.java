package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.EquipmentCategory;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the EquipmentCategory entity.
 */
@SuppressWarnings("unused")
@Repository
public interface EquipmentCategoryRepository extends JpaRepository<EquipmentCategory, Long>, JpaSpecificationExecutor<EquipmentCategory> {}
