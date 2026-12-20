package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.DashboardCarousel;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DashboardCarousel entity.
 */
@SuppressWarnings("unused")
@Repository
@JaversSpringDataAuditable
public interface DashboardCarouselRepository extends JpaRepository<DashboardCarousel, Long>, JpaSpecificationExecutor<DashboardCarousel> {}
