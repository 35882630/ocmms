package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.OtDevice;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OtDevice entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface OtDeviceRepository extends JpaRepository<OtDevice, Long>, JpaSpecificationExecutor<OtDevice> {}
