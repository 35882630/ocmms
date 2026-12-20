package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaterialOutstock;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaterialOutstock entity.
 */
@Repository
@JaversSpringDataAuditable
public interface MaterialOutstockRepository extends JpaRepository<MaterialOutstock, Long>, JpaSpecificationExecutor<MaterialOutstock> {
    default Optional<MaterialOutstock> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<MaterialOutstock> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<MaterialOutstock> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select materialOutstock from MaterialOutstock materialOutstock left join fetch materialOutstock.receiver left join fetch materialOutstock.keeper left join fetch materialOutstock.workTask",
        countQuery = "select count(materialOutstock) from MaterialOutstock materialOutstock"
    )
    Page<MaterialOutstock> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select materialOutstock from MaterialOutstock materialOutstock left join fetch materialOutstock.receiver left join fetch materialOutstock.keeper left join fetch materialOutstock.workTask"
    )
    List<MaterialOutstock> findAllWithToOneRelationships();

    @Query(
        "select materialOutstock from MaterialOutstock materialOutstock left join fetch materialOutstock.receiver left join fetch materialOutstock.keeper left join fetch materialOutstock.workTask where materialOutstock.id =:id"
    )
    Optional<MaterialOutstock> findOneWithToOneRelationships(@Param("id") Long id);
}
