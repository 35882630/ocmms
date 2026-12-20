package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.StockLocation;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the StockLocation entity.
 */
@Repository
@JaversSpringDataAuditable
public interface StockLocationRepository extends JpaRepository<StockLocation, Long> {
    default Optional<StockLocation> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<StockLocation> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<StockLocation> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select stockLocation from StockLocation stockLocation left join fetch stockLocation.warehouse",
        countQuery = "select count(stockLocation) from StockLocation stockLocation"
    )
    Page<StockLocation> findAllWithToOneRelationships(Pageable pageable);

    @Query("select stockLocation from StockLocation stockLocation left join fetch stockLocation.warehouse")
    List<StockLocation> findAllWithToOneRelationships();

    @Query("select stockLocation from StockLocation stockLocation left join fetch stockLocation.warehouse where stockLocation.id =:id")
    Optional<StockLocation> findOneWithToOneRelationships(@Param("id") Long id);
}
