package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.LotoHazardousPoint;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface LotoHazardousPointRepositoryWithBagRelationships {
    Optional<LotoHazardousPoint> fetchBagRelationships(Optional<LotoHazardousPoint> lotoHazardousPoint);

    List<LotoHazardousPoint> fetchBagRelationships(List<LotoHazardousPoint> lotoHazardousPoints);

    Page<LotoHazardousPoint> fetchBagRelationships(Page<LotoHazardousPoint> lotoHazardousPoints);
}
