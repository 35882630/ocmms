package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.CostCenter;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the CostCenter entity.
 */
@Repository
@JaversSpringDataAuditable
public interface CostCenterRepository extends JpaRepository<CostCenter, Long>, JpaSpecificationExecutor<CostCenter> {
    default Optional<CostCenter> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<CostCenter> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<CostCenter> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select costCenter from CostCenter costCenter left join fetch costCenter.organization",
        countQuery = "select count(costCenter) from CostCenter costCenter"
    )
    Page<CostCenter> findAllWithToOneRelationships(Pageable pageable);

    @Query("select costCenter from CostCenter costCenter left join fetch costCenter.organization")
    List<CostCenter> findAllWithToOneRelationships();

    @Query("select costCenter from CostCenter costCenter left join fetch costCenter.organization where costCenter.id =:id")
    Optional<CostCenter> findOneWithToOneRelationships(@Param("id") Long id);
}
