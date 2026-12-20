package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkPermitRiskAnalysis;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the WorkPermitRiskAnalysis entity.
 */
@Repository
@JaversSpringDataAuditable
public interface WorkPermitRiskAnalysisRepository
    extends JpaRepository<WorkPermitRiskAnalysis, Long>, JpaSpecificationExecutor<WorkPermitRiskAnalysis>
{
    default Optional<WorkPermitRiskAnalysis> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<WorkPermitRiskAnalysis> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<WorkPermitRiskAnalysis> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select workPermitRiskAnalysis from WorkPermitRiskAnalysis workPermitRiskAnalysis left join fetch workPermitRiskAnalysis.workPermit left join fetch workPermitRiskAnalysis.assessedBy",
        countQuery = "select count(workPermitRiskAnalysis) from WorkPermitRiskAnalysis workPermitRiskAnalysis"
    )
    Page<WorkPermitRiskAnalysis> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select workPermitRiskAnalysis from WorkPermitRiskAnalysis workPermitRiskAnalysis left join fetch workPermitRiskAnalysis.workPermit left join fetch workPermitRiskAnalysis.assessedBy"
    )
    List<WorkPermitRiskAnalysis> findAllWithToOneRelationships();

    @Query(
        "select workPermitRiskAnalysis from WorkPermitRiskAnalysis workPermitRiskAnalysis left join fetch workPermitRiskAnalysis.workPermit left join fetch workPermitRiskAnalysis.assessedBy where workPermitRiskAnalysis.id =:id"
    )
    Optional<WorkPermitRiskAnalysis> findOneWithToOneRelationships(@Param("id") Long id);
}
