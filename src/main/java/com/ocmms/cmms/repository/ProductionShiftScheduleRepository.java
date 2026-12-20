package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProductionShiftSchedule;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProductionShiftSchedule entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProductionShiftScheduleRepository
    extends JpaRepository<ProductionShiftSchedule, Long>, JpaSpecificationExecutor<ProductionShiftSchedule>
{
    default Optional<ProductionShiftSchedule> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProductionShiftSchedule> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProductionShiftSchedule> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select productionShiftSchedule from ProductionShiftSchedule productionShiftSchedule left join fetch productionShiftSchedule.workShift left join fetch productionShiftSchedule.plantSection left join fetch productionShiftSchedule.processOrder",
        countQuery = "select count(productionShiftSchedule) from ProductionShiftSchedule productionShiftSchedule"
    )
    Page<ProductionShiftSchedule> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select productionShiftSchedule from ProductionShiftSchedule productionShiftSchedule left join fetch productionShiftSchedule.workShift left join fetch productionShiftSchedule.plantSection left join fetch productionShiftSchedule.processOrder"
    )
    List<ProductionShiftSchedule> findAllWithToOneRelationships();

    @Query(
        "select productionShiftSchedule from ProductionShiftSchedule productionShiftSchedule left join fetch productionShiftSchedule.workShift left join fetch productionShiftSchedule.plantSection left join fetch productionShiftSchedule.processOrder where productionShiftSchedule.id =:id"
    )
    Optional<ProductionShiftSchedule> findOneWithToOneRelationships(@Param("id") Long id);
}
