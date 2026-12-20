package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProjectExecutionRecord;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProjectExecutionRecord entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProjectExecutionRecordRepository
    extends JpaRepository<ProjectExecutionRecord, Long>, JpaSpecificationExecutor<ProjectExecutionRecord>
{
    default Optional<ProjectExecutionRecord> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProjectExecutionRecord> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProjectExecutionRecord> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select projectExecutionRecord from ProjectExecutionRecord projectExecutionRecord left join fetch projectExecutionRecord.projectTask left join fetch projectExecutionRecord.recordedBy",
        countQuery = "select count(projectExecutionRecord) from ProjectExecutionRecord projectExecutionRecord"
    )
    Page<ProjectExecutionRecord> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select projectExecutionRecord from ProjectExecutionRecord projectExecutionRecord left join fetch projectExecutionRecord.projectTask left join fetch projectExecutionRecord.recordedBy"
    )
    List<ProjectExecutionRecord> findAllWithToOneRelationships();

    @Query(
        "select projectExecutionRecord from ProjectExecutionRecord projectExecutionRecord left join fetch projectExecutionRecord.projectTask left join fetch projectExecutionRecord.recordedBy where projectExecutionRecord.id =:id"
    )
    Optional<ProjectExecutionRecord> findOneWithToOneRelationships(@Param("id") Long id);
}
