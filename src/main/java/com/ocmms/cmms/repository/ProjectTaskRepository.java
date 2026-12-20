package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProjectTask;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProjectTask entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProjectTaskRepository extends JpaRepository<ProjectTask, Long>, JpaSpecificationExecutor<ProjectTask> {
    default Optional<ProjectTask> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProjectTask> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProjectTask> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select projectTask from ProjectTask projectTask left join fetch projectTask.project left join fetch projectTask.plan left join fetch projectTask.parent left join fetch projectTask.assignee",
        countQuery = "select count(projectTask) from ProjectTask projectTask"
    )
    Page<ProjectTask> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select projectTask from ProjectTask projectTask left join fetch projectTask.project left join fetch projectTask.plan left join fetch projectTask.parent left join fetch projectTask.assignee"
    )
    List<ProjectTask> findAllWithToOneRelationships();

    @Query(
        "select projectTask from ProjectTask projectTask left join fetch projectTask.project left join fetch projectTask.plan left join fetch projectTask.parent left join fetch projectTask.assignee where projectTask.id =:id"
    )
    Optional<ProjectTask> findOneWithToOneRelationships(@Param("id") Long id);
}
