package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkPermit;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the WorkPermit entity.
 *
 * When extending this class, extend WorkPermitRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
@JaversSpringDataAuditable
public interface WorkPermitRepository extends WorkPermitRepositoryWithBagRelationships, JpaRepository<WorkPermit, Long> {
    default Optional<WorkPermit> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findOneWithToOneRelationships(id));
    }

    default List<WorkPermit> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships());
    }

    default Page<WorkPermit> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships(pageable));
    }

    @Query(
        value = "select workPermit from WorkPermit workPermit left join fetch workPermit.requester left join fetch workPermit.functionalLocation left join fetch workPermit.equipment",
        countQuery = "select count(workPermit) from WorkPermit workPermit"
    )
    Page<WorkPermit> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select workPermit from WorkPermit workPermit left join fetch workPermit.requester left join fetch workPermit.functionalLocation left join fetch workPermit.equipment"
    )
    List<WorkPermit> findAllWithToOneRelationships();

    @Query(
        "select workPermit from WorkPermit workPermit left join fetch workPermit.requester left join fetch workPermit.functionalLocation left join fetch workPermit.equipment where workPermit.id =:id"
    )
    Optional<WorkPermit> findOneWithToOneRelationships(@Param("id") Long id);
}
