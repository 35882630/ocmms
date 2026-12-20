package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaterialDiscipline;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaterialDiscipline entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface MaterialDisciplineRepository
    extends JpaRepository<MaterialDiscipline, Long>, JpaSpecificationExecutor<MaterialDiscipline> {}
