package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.EhssCriticalType;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the EhssCriticalType entity.
 */
@Repository
@JaversSpringDataAuditable
public interface EhssCriticalTypeRepository extends JpaRepository<EhssCriticalType, Long>, JpaSpecificationExecutor<EhssCriticalType> {
    default Optional<EhssCriticalType> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<EhssCriticalType> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<EhssCriticalType> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select ehssCriticalType from EhssCriticalType ehssCriticalType left join fetch ehssCriticalType.parentCriticalType",
        countQuery = "select count(ehssCriticalType) from EhssCriticalType ehssCriticalType"
    )
    Page<EhssCriticalType> findAllWithToOneRelationships(Pageable pageable);

    @Query("select ehssCriticalType from EhssCriticalType ehssCriticalType left join fetch ehssCriticalType.parentCriticalType")
    List<EhssCriticalType> findAllWithToOneRelationships();

    @Query(
        "select ehssCriticalType from EhssCriticalType ehssCriticalType left join fetch ehssCriticalType.parentCriticalType where ehssCriticalType.id =:id"
    )
    Optional<EhssCriticalType> findOneWithToOneRelationships(@Param("id") Long id);
}
