package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MaterialStockBalance;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MaterialStockBalance entity.
 */
@Repository
@JaversSpringDataAuditable
public interface MaterialStockBalanceRepository extends JpaRepository<MaterialStockBalance, Long> {
    default Optional<MaterialStockBalance> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<MaterialStockBalance> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<MaterialStockBalance> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select materialStockBalance from MaterialStockBalance materialStockBalance left join fetch materialStockBalance.material left join fetch materialStockBalance.location",
        countQuery = "select count(materialStockBalance) from MaterialStockBalance materialStockBalance"
    )
    Page<MaterialStockBalance> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select materialStockBalance from MaterialStockBalance materialStockBalance left join fetch materialStockBalance.material left join fetch materialStockBalance.location"
    )
    List<MaterialStockBalance> findAllWithToOneRelationships();

    @Query(
        "select materialStockBalance from MaterialStockBalance materialStockBalance left join fetch materialStockBalance.material left join fetch materialStockBalance.location where materialStockBalance.id =:id"
    )
    Optional<MaterialStockBalance> findOneWithToOneRelationships(@Param("id") Long id);
}
