package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProcessAlarmDefinition;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProcessAlarmDefinition entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProcessAlarmDefinitionRepository
    extends JpaRepository<ProcessAlarmDefinition, Long>, JpaSpecificationExecutor<ProcessAlarmDefinition>
{
    default Optional<ProcessAlarmDefinition> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProcessAlarmDefinition> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProcessAlarmDefinition> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select processAlarmDefinition from ProcessAlarmDefinition processAlarmDefinition left join fetch processAlarmDefinition.otDevice left join fetch processAlarmDefinition.equipment",
        countQuery = "select count(processAlarmDefinition) from ProcessAlarmDefinition processAlarmDefinition"
    )
    Page<ProcessAlarmDefinition> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select processAlarmDefinition from ProcessAlarmDefinition processAlarmDefinition left join fetch processAlarmDefinition.otDevice left join fetch processAlarmDefinition.equipment"
    )
    List<ProcessAlarmDefinition> findAllWithToOneRelationships();

    @Query(
        "select processAlarmDefinition from ProcessAlarmDefinition processAlarmDefinition left join fetch processAlarmDefinition.otDevice left join fetch processAlarmDefinition.equipment where processAlarmDefinition.id =:id"
    )
    Optional<ProcessAlarmDefinition> findOneWithToOneRelationships(@Param("id") Long id);
}
