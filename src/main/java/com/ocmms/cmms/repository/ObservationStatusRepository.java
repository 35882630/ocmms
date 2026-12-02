package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ObservationStatus;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ObservationStatus entity.
 */
@SuppressWarnings("unused")
@Repository
public interface ObservationStatusRepository extends JpaRepository<ObservationStatus, Long>, JpaSpecificationExecutor<ObservationStatus> {}
