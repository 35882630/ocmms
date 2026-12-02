package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkTaskCategory;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the WorkTaskCategory entity.
 */
@SuppressWarnings("unused")
@Repository
public interface WorkTaskCategoryRepository extends JpaRepository<WorkTaskCategory, Long>, JpaSpecificationExecutor<WorkTaskCategory> {}
