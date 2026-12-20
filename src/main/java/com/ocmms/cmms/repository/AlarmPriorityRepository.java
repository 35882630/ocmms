package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.AlarmPriority;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AlarmPriority entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface AlarmPriorityRepository extends JpaRepository<AlarmPriority, Long>, JpaSpecificationExecutor<AlarmPriority> {}
