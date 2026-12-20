package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.OtTagConfiguration;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OtTagConfiguration entity.
 */
@Repository
@JaversSpringDataAuditable
public interface OtTagConfigurationRepository
    extends JpaRepository<OtTagConfiguration, Long>, JpaSpecificationExecutor<OtTagConfiguration>
{
    default Optional<OtTagConfiguration> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<OtTagConfiguration> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<OtTagConfiguration> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select otTagConfiguration from OtTagConfiguration otTagConfiguration left join fetch otTagConfiguration.dataSource",
        countQuery = "select count(otTagConfiguration) from OtTagConfiguration otTagConfiguration"
    )
    Page<OtTagConfiguration> findAllWithToOneRelationships(Pageable pageable);

    @Query("select otTagConfiguration from OtTagConfiguration otTagConfiguration left join fetch otTagConfiguration.dataSource")
    List<OtTagConfiguration> findAllWithToOneRelationships();

    @Query(
        "select otTagConfiguration from OtTagConfiguration otTagConfiguration left join fetch otTagConfiguration.dataSource where otTagConfiguration.id =:id"
    )
    Optional<OtTagConfiguration> findOneWithToOneRelationships(@Param("id") Long id);
}
