package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.OnStreamFactor;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OnStreamFactor entity.
 */
@Repository
@JaversSpringDataAuditable
public interface OnStreamFactorRepository extends JpaRepository<OnStreamFactor, Long>, JpaSpecificationExecutor<OnStreamFactor> {
    default Optional<OnStreamFactor> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<OnStreamFactor> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<OnStreamFactor> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select onStreamFactor from OnStreamFactor onStreamFactor left join fetch onStreamFactor.uom left join fetch onStreamFactor.dashboardSubTopic",
        countQuery = "select count(onStreamFactor) from OnStreamFactor onStreamFactor"
    )
    Page<OnStreamFactor> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select onStreamFactor from OnStreamFactor onStreamFactor left join fetch onStreamFactor.uom left join fetch onStreamFactor.dashboardSubTopic"
    )
    List<OnStreamFactor> findAllWithToOneRelationships();

    @Query(
        "select onStreamFactor from OnStreamFactor onStreamFactor left join fetch onStreamFactor.uom left join fetch onStreamFactor.dashboardSubTopic where onStreamFactor.id =:id"
    )
    Optional<OnStreamFactor> findOneWithToOneRelationships(@Param("id") Long id);
}
