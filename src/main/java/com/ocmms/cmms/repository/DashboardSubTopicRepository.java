package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.DashboardSubTopic;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DashboardSubTopic entity.
 */
@Repository
@JaversSpringDataAuditable
public interface DashboardSubTopicRepository extends JpaRepository<DashboardSubTopic, Long>, JpaSpecificationExecutor<DashboardSubTopic> {
    default Optional<DashboardSubTopic> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<DashboardSubTopic> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<DashboardSubTopic> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select dashboardSubTopic from DashboardSubTopic dashboardSubTopic left join fetch dashboardSubTopic.dashboardTopic left join fetch dashboardSubTopic.owner left join fetch dashboardSubTopic.otTagName",
        countQuery = "select count(dashboardSubTopic) from DashboardSubTopic dashboardSubTopic"
    )
    Page<DashboardSubTopic> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select dashboardSubTopic from DashboardSubTopic dashboardSubTopic left join fetch dashboardSubTopic.dashboardTopic left join fetch dashboardSubTopic.owner left join fetch dashboardSubTopic.otTagName"
    )
    List<DashboardSubTopic> findAllWithToOneRelationships();

    @Query(
        "select dashboardSubTopic from DashboardSubTopic dashboardSubTopic left join fetch dashboardSubTopic.dashboardTopic left join fetch dashboardSubTopic.owner left join fetch dashboardSubTopic.otTagName where dashboardSubTopic.id =:id"
    )
    Optional<DashboardSubTopic> findOneWithToOneRelationships(@Param("id") Long id);
}
