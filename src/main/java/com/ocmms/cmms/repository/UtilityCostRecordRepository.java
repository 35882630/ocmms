package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.UtilityCostRecord;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the UtilityCostRecord entity.
 */
@Repository
@JaversSpringDataAuditable
public interface UtilityCostRecordRepository extends JpaRepository<UtilityCostRecord, Long>, JpaSpecificationExecutor<UtilityCostRecord> {
    default Optional<UtilityCostRecord> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<UtilityCostRecord> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<UtilityCostRecord> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select utilityCostRecord from UtilityCostRecord utilityCostRecord left join fetch utilityCostRecord.meter left join fetch utilityCostRecord.currency",
        countQuery = "select count(utilityCostRecord) from UtilityCostRecord utilityCostRecord"
    )
    Page<UtilityCostRecord> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select utilityCostRecord from UtilityCostRecord utilityCostRecord left join fetch utilityCostRecord.meter left join fetch utilityCostRecord.currency"
    )
    List<UtilityCostRecord> findAllWithToOneRelationships();

    @Query(
        "select utilityCostRecord from UtilityCostRecord utilityCostRecord left join fetch utilityCostRecord.meter left join fetch utilityCostRecord.currency where utilityCostRecord.id =:id"
    )
    Optional<UtilityCostRecord> findOneWithToOneRelationships(@Param("id") Long id);
}
