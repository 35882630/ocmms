package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkPermitPpe;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the WorkPermitPpe entity.
 */
@Repository
@JaversSpringDataAuditable
public interface WorkPermitPpeRepository extends JpaRepository<WorkPermitPpe, Long>, JpaSpecificationExecutor<WorkPermitPpe> {
    default Optional<WorkPermitPpe> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<WorkPermitPpe> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<WorkPermitPpe> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select workPermitPpe from WorkPermitPpe workPermitPpe left join fetch workPermitPpe.workPermit left join fetch workPermitPpe.ppeType left join fetch workPermitPpe.verifiedBy",
        countQuery = "select count(workPermitPpe) from WorkPermitPpe workPermitPpe"
    )
    Page<WorkPermitPpe> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select workPermitPpe from WorkPermitPpe workPermitPpe left join fetch workPermitPpe.workPermit left join fetch workPermitPpe.ppeType left join fetch workPermitPpe.verifiedBy"
    )
    List<WorkPermitPpe> findAllWithToOneRelationships();

    @Query(
        "select workPermitPpe from WorkPermitPpe workPermitPpe left join fetch workPermitPpe.workPermit left join fetch workPermitPpe.ppeType left join fetch workPermitPpe.verifiedBy where workPermitPpe.id =:id"
    )
    Optional<WorkPermitPpe> findOneWithToOneRelationships(@Param("id") Long id);
}
