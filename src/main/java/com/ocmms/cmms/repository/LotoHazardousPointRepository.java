package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.LotoHazardousPoint;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the LotoHazardousPoint entity.
 *
 * When extending this class, extend LotoHazardousPointRepositoryWithBagRelationships too.
 * For more information refer to https://github.com/jhipster/generator-jhipster/issues/17990.
 */
@Repository
@JaversSpringDataAuditable
public interface LotoHazardousPointRepository
    extends
        LotoHazardousPointRepositoryWithBagRelationships,
        JpaRepository<LotoHazardousPoint, Long>,
        JpaSpecificationExecutor<LotoHazardousPoint>
{
    default Optional<LotoHazardousPoint> findOneWithEagerRelationships(Long id) {
        return this.fetchBagRelationships(this.findOneWithToOneRelationships(id));
    }

    default List<LotoHazardousPoint> findAllWithEagerRelationships() {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships());
    }

    default Page<LotoHazardousPoint> findAllWithEagerRelationships(Pageable pageable) {
        return this.fetchBagRelationships(this.findAllWithToOneRelationships(pageable));
    }

    @Query(
        value = "select lotoHazardousPoint from LotoHazardousPoint lotoHazardousPoint left join fetch lotoHazardousPoint.lotoPotentialHazardous left join fetch lotoHazardousPoint.developedBy left join fetch lotoHazardousPoint.reviewedBy left join fetch lotoHazardousPoint.releasedBy",
        countQuery = "select count(lotoHazardousPoint) from LotoHazardousPoint lotoHazardousPoint"
    )
    Page<LotoHazardousPoint> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select lotoHazardousPoint from LotoHazardousPoint lotoHazardousPoint left join fetch lotoHazardousPoint.lotoPotentialHazardous left join fetch lotoHazardousPoint.developedBy left join fetch lotoHazardousPoint.reviewedBy left join fetch lotoHazardousPoint.releasedBy"
    )
    List<LotoHazardousPoint> findAllWithToOneRelationships();

    @Query(
        "select lotoHazardousPoint from LotoHazardousPoint lotoHazardousPoint left join fetch lotoHazardousPoint.lotoPotentialHazardous left join fetch lotoHazardousPoint.developedBy left join fetch lotoHazardousPoint.reviewedBy left join fetch lotoHazardousPoint.releasedBy where lotoHazardousPoint.id =:id"
    )
    Optional<LotoHazardousPoint> findOneWithToOneRelationships(@Param("id") Long id);
}
