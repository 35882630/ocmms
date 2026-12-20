package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.OtDataSource;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OtDataSource entity.
 */
@Repository
@JaversSpringDataAuditable
public interface OtDataSourceRepository extends JpaRepository<OtDataSource, Long>, JpaSpecificationExecutor<OtDataSource> {
    default Optional<OtDataSource> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<OtDataSource> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<OtDataSource> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select otDataSource from OtDataSource otDataSource left join fetch otDataSource.otDevice",
        countQuery = "select count(otDataSource) from OtDataSource otDataSource"
    )
    Page<OtDataSource> findAllWithToOneRelationships(Pageable pageable);

    @Query("select otDataSource from OtDataSource otDataSource left join fetch otDataSource.otDevice")
    List<OtDataSource> findAllWithToOneRelationships();

    @Query("select otDataSource from OtDataSource otDataSource left join fetch otDataSource.otDevice where otDataSource.id =:id")
    Optional<OtDataSource> findOneWithToOneRelationships(@Param("id") Long id);
}
