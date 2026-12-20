package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaterialStockLine;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaterialStockLine entity.
 */
@Repository
@JaversSpringDataAuditable
public interface MaterialStockLineRepository extends JpaRepository<MaterialStockLine, Long> {
    default Optional<MaterialStockLine> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<MaterialStockLine> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<MaterialStockLine> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select materialStockLine from MaterialStockLine materialStockLine left join fetch materialStockLine.material left join fetch materialStockLine.location left join fetch materialStockLine.procurement",
        countQuery = "select count(materialStockLine) from MaterialStockLine materialStockLine"
    )
    Page<MaterialStockLine> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select materialStockLine from MaterialStockLine materialStockLine left join fetch materialStockLine.material left join fetch materialStockLine.location left join fetch materialStockLine.procurement"
    )
    List<MaterialStockLine> findAllWithToOneRelationships();

    @Query(
        "select materialStockLine from MaterialStockLine materialStockLine left join fetch materialStockLine.material left join fetch materialStockLine.location left join fetch materialStockLine.procurement where materialStockLine.id =:id"
    )
    Optional<MaterialStockLine> findOneWithToOneRelationships(@Param("id") Long id);
}
