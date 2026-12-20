package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProcessAlarmChangeLog;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProcessAlarmChangeLog entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProcessAlarmChangeLogRepository
    extends JpaRepository<ProcessAlarmChangeLog, Long>, JpaSpecificationExecutor<ProcessAlarmChangeLog>
{
    default Optional<ProcessAlarmChangeLog> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProcessAlarmChangeLog> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProcessAlarmChangeLog> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select processAlarmChangeLog from ProcessAlarmChangeLog processAlarmChangeLog left join fetch processAlarmChangeLog.releasedBy left join fetch processAlarmChangeLog.reviewedBy left join fetch processAlarmChangeLog.developedBy left join fetch processAlarmChangeLog.processAlarmDefinition",
        countQuery = "select count(processAlarmChangeLog) from ProcessAlarmChangeLog processAlarmChangeLog"
    )
    Page<ProcessAlarmChangeLog> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select processAlarmChangeLog from ProcessAlarmChangeLog processAlarmChangeLog left join fetch processAlarmChangeLog.releasedBy left join fetch processAlarmChangeLog.reviewedBy left join fetch processAlarmChangeLog.developedBy left join fetch processAlarmChangeLog.processAlarmDefinition"
    )
    List<ProcessAlarmChangeLog> findAllWithToOneRelationships();

    @Query(
        "select processAlarmChangeLog from ProcessAlarmChangeLog processAlarmChangeLog left join fetch processAlarmChangeLog.releasedBy left join fetch processAlarmChangeLog.reviewedBy left join fetch processAlarmChangeLog.developedBy left join fetch processAlarmChangeLog.processAlarmDefinition where processAlarmChangeLog.id =:id"
    )
    Optional<ProcessAlarmChangeLog> findOneWithToOneRelationships(@Param("id") Long id);
}
