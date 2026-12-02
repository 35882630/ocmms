package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkTask;
import java.util.List;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the WorkTask entity.
 *
 * When extending this class, extend WorkTaskRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
public interface WorkTaskRepository
    extends WorkTaskRepositoryWithBagRelationships, JpaRepository<WorkTask, Long>, JpaSpecificationExecutor<WorkTask>
{
    default Optional<WorkTask> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findOneWithToOneRelationships(id));
    }

    default List<WorkTask> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships());
    }

    default Page<WorkTask> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships(pageable));
    }

    @Query(
        value = "select workTask from WorkTask workTask left join fetch workTask.observationHazardous left join fetch workTask.functionalLocation left join fetch workTask.equipment left join fetch workTask.workTaskPriority left join fetch workTask.owner left join fetch workTask.observationStatus left join fetch workTask.approver",
        countQuery = "select count(workTask) from WorkTask workTask"
    )
    Page<WorkTask> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select workTask from WorkTask workTask left join fetch workTask.observationHazardous left join fetch workTask.functionalLocation left join fetch workTask.equipment left join fetch workTask.workTaskPriority left join fetch workTask.owner left join fetch workTask.observationStatus left join fetch workTask.approver"
    )
    List<WorkTask> findAllWithToOneRelationships();

    @Query(
        "select workTask from WorkTask workTask left join fetch workTask.observationHazardous left join fetch workTask.functionalLocation left join fetch workTask.equipment left join fetch workTask.workTaskPriority left join fetch workTask.owner left join fetch workTask.observationStatus left join fetch workTask.approver where workTask.id =:id"
    )
    Optional<WorkTask> findOneWithToOneRelationships(@Param("id") Long id);
}
