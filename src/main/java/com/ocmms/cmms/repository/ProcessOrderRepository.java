package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProcessOrder;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProcessOrder entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProcessOrderRepository extends JpaRepository<ProcessOrder, Long>, JpaSpecificationExecutor<ProcessOrder> {
    default Optional<ProcessOrder> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProcessOrder> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProcessOrder> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select processOrder from ProcessOrder processOrder left join fetch processOrder.unitOfMeasure left join fetch processOrder.customer left join fetch processOrder.productLabelTemplate",
        countQuery = "select count(processOrder) from ProcessOrder processOrder"
    )
    Page<ProcessOrder> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select processOrder from ProcessOrder processOrder left join fetch processOrder.unitOfMeasure left join fetch processOrder.customer left join fetch processOrder.productLabelTemplate"
    )
    List<ProcessOrder> findAllWithToOneRelationships();

    @Query(
        "select processOrder from ProcessOrder processOrder left join fetch processOrder.unitOfMeasure left join fetch processOrder.customer left join fetch processOrder.productLabelTemplate where processOrder.id =:id"
    )
    Optional<ProcessOrder> findOneWithToOneRelationships(@Param("id") Long id);
}
