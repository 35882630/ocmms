package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ReportDefine;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ReportDefine entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface ReportDefineRepository extends JpaRepository<ReportDefine, Long>, JpaSpecificationExecutor<ReportDefine> {}
