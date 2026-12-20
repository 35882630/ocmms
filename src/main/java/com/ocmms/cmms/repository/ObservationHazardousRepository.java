package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ObservationHazardous;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ObservationHazardous entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ObservationHazardousRepository
    extends JpaRepository<ObservationHazardous, Long>, JpaSpecificationExecutor<ObservationHazardous>
{
    default Optional<ObservationHazardous> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ObservationHazardous> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ObservationHazardous> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select observationHazardous from ObservationHazardous observationHazardous left join fetch observationHazardous.submitter left join fetch observationHazardous.owner left join fetch observationHazardous.functionalLocation left join fetch observationHazardous.equipment left join fetch observationHazardous.abcIndicator",
        countQuery = "select count(observationHazardous) from ObservationHazardous observationHazardous"
    )
    Page<ObservationHazardous> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select observationHazardous from ObservationHazardous observationHazardous left join fetch observationHazardous.submitter left join fetch observationHazardous.owner left join fetch observationHazardous.functionalLocation left join fetch observationHazardous.equipment left join fetch observationHazardous.abcIndicator"
    )
    List<ObservationHazardous> findAllWithToOneRelationships();

    @Query(
        "select observationHazardous from ObservationHazardous observationHazardous left join fetch observationHazardous.submitter left join fetch observationHazardous.owner left join fetch observationHazardous.functionalLocation left join fetch observationHazardous.equipment left join fetch observationHazardous.abcIndicator where observationHazardous.id =:id"
    )
    Optional<ObservationHazardous> findOneWithToOneRelationships(@Param("id") Long id);
}
