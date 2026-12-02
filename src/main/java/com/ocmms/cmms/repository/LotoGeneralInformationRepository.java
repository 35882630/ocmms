package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.LotoGeneralInformation;
import org.springframework.data.jpa.repository.*;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the LotoGeneralInformation entity.
 */
@SuppressWarnings("unused")
@Repository
public interface LotoGeneralInformationRepository
    extends JpaRepository<LotoGeneralInformation, Long>, JpaSpecificationExecutor<LotoGeneralInformation> {}
