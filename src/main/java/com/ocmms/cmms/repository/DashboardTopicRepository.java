package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.DashboardTopic;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DashboardTopic entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface DashboardTopicRepository extends JpaRepository<DashboardTopic, Long>, JpaSpecificationExecutor<DashboardTopic> {}
