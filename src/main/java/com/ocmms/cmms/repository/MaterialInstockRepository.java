package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaterialInstock;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaterialInstock entity.
 */
@Repository
@JaversSpringDataAuditable
public interface MaterialInstockRepository extends JpaRepository<MaterialInstock, Long>, JpaSpecificationExecutor<MaterialInstock> {
    default Optional<MaterialInstock> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<MaterialInstock> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<MaterialInstock> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select materialInstock from MaterialInstock materialInstock left join fetch materialInstock.receiver left join fetch materialInstock.stockLocation",
        countQuery = "select count(materialInstock) from MaterialInstock materialInstock"
    )
    Page<MaterialInstock> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select materialInstock from MaterialInstock materialInstock left join fetch materialInstock.receiver left join fetch materialInstock.stockLocation"
    )
    List<MaterialInstock> findAllWithToOneRelationships();

    @Query(
        "select materialInstock from MaterialInstock materialInstock left join fetch materialInstock.receiver left join fetch materialInstock.stockLocation where materialInstock.id =:id"
    )
    Optional<MaterialInstock> findOneWithToOneRelationships(@Param("id") Long id);
}
