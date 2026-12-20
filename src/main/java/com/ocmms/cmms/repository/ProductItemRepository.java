package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProductItem;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProductItem entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProductItemRepository extends JpaRepository<ProductItem, Long>, JpaSpecificationExecutor<ProductItem> {
    default Optional<ProductItem> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProductItem> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProductItem> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select productItem from ProductItem productItem left join fetch productItem.uom left join fetch productItem.dashboardSubTopic",
        countQuery = "select count(productItem) from ProductItem productItem"
    )
    Page<ProductItem> findAllWithToOneRelationships(Pageable pageable);

    @Query("select productItem from ProductItem productItem left join fetch productItem.uom left join fetch productItem.dashboardSubTopic")
    List<ProductItem> findAllWithToOneRelationships();

    @Query(
        "select productItem from ProductItem productItem left join fetch productItem.uom left join fetch productItem.dashboardSubTopic where productItem.id =:id"
    )
    Optional<ProductItem> findOneWithToOneRelationships(@Param("id") Long id);
}
