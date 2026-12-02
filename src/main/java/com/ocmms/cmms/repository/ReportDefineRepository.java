package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ReportDefine;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ReportDefine entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ReportDefineRepository extends JpaRepository<ReportDefine, Long>, JpaSpecificationExecutor<ReportDefine> {}
