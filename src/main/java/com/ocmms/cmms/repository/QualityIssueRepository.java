package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.QualityIssue;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the QualityIssue entity.
 */
@Repository
@JaversSpringDataAuditable
public interface QualityIssueRepository extends JpaRepository<QualityIssue, Long>, JpaSpecificationExecutor<QualityIssue> {
    default Optional<QualityIssue> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<QualityIssue> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<QualityIssue> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select qualityIssue from QualityIssue qualityIssue left join fetch qualityIssue.uom left join fetch qualityIssue.dashboardSubTopic",
        countQuery = "select count(qualityIssue) from QualityIssue qualityIssue"
    )
    Page<QualityIssue> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select qualityIssue from QualityIssue qualityIssue left join fetch qualityIssue.uom left join fetch qualityIssue.dashboardSubTopic"
    )
    List<QualityIssue> findAllWithToOneRelationships();

    @Query(
        "select qualityIssue from QualityIssue qualityIssue left join fetch qualityIssue.uom left join fetch qualityIssue.dashboardSubTopic where qualityIssue.id =:id"
    )
    Optional<QualityIssue> findOneWithToOneRelationships(@Param("id") Long id);
}
