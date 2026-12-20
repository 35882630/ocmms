package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProductionRecord;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProductionRecord entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProductionRecordRepository extends JpaRepository<ProductionRecord, Long>, JpaSpecificationExecutor<ProductionRecord> {
    default Optional<ProductionRecord> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProductionRecord> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProductionRecord> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select productionRecord from ProductionRecord productionRecord left join fetch productionRecord.productionShiftSchedule left join fetch productionRecord.plantSection left join fetch productionRecord.unit left join fetch productionRecord.processOrder",
        countQuery = "select count(productionRecord) from ProductionRecord productionRecord"
    )
    Page<ProductionRecord> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select productionRecord from ProductionRecord productionRecord left join fetch productionRecord.productionShiftSchedule left join fetch productionRecord.plantSection left join fetch productionRecord.unit left join fetch productionRecord.processOrder"
    )
    List<ProductionRecord> findAllWithToOneRelationships();

    @Query(
        "select productionRecord from ProductionRecord productionRecord left join fetch productionRecord.productionShiftSchedule left join fetch productionRecord.plantSection left join fetch productionRecord.unit left join fetch productionRecord.processOrder where productionRecord.id =:id"
    )
    Optional<ProductionRecord> findOneWithToOneRelationships(@Param("id") Long id);
}
