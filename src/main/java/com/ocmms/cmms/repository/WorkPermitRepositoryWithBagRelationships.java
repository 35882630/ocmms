package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkPermit;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface WorkPermitRepositoryWithBagRelationships {
    Optional<WorkPermit> fetchBagRelationships(Optional<WorkPermit> workPermit);

    List<WorkPermit> fetchBagRelationships(List<WorkPermit> workPermits);

    Page<WorkPermit> fetchBagRelationships(Page<WorkPermit> workPermits);
}
