package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkTask;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;

public interface WorkTaskRepositoryWithBagRelationships {
    Optional<WorkTask> fetchBagRelationships(Optional<WorkTask> workTask);

    List<WorkTask> fetchBagRelationships(List<WorkTask> workTasks);

    Page<WorkTask> fetchBagRelationships(Page<WorkTask> workTasks);
}
