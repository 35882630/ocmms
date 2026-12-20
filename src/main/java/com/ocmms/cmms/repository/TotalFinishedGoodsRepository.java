package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.TotalFinishedGoods;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the TotalFinishedGoods entity.
 */
@Repository
@JaversSpringDataAuditable
public interface TotalFinishedGoodsRepository
    extends JpaRepository<TotalFinishedGoods, Long>, JpaSpecificationExecutor<TotalFinishedGoods>
{
    default Optional<TotalFinishedGoods> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<TotalFinishedGoods> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<TotalFinishedGoods> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select totalFinishedGoods from TotalFinishedGoods totalFinishedGoods left join fetch totalFinishedGoods.uom left join fetch totalFinishedGoods.dashboardSubTopic",
        countQuery = "select count(totalFinishedGoods) from TotalFinishedGoods totalFinishedGoods"
    )
    Page<TotalFinishedGoods> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select totalFinishedGoods from TotalFinishedGoods totalFinishedGoods left join fetch totalFinishedGoods.uom left join fetch totalFinishedGoods.dashboardSubTopic"
    )
    List<TotalFinishedGoods> findAllWithToOneRelationships();

    @Query(
        "select totalFinishedGoods from TotalFinishedGoods totalFinishedGoods left join fetch totalFinishedGoods.uom left join fetch totalFinishedGoods.dashboardSubTopic where totalFinishedGoods.id =:id"
    )
    Optional<TotalFinishedGoods> findOneWithToOneRelationships(@Param("id") Long id);
}
