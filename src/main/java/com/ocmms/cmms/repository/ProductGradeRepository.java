package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProductGrade;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProductGrade entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProductGradeRepository extends JpaRepository<ProductGrade, Long>, JpaSpecificationExecutor<ProductGrade> {
    default Optional<ProductGrade> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProductGrade> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProductGrade> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select productGrade from ProductGrade productGrade left join fetch productGrade.uom left join fetch productGrade.dashboardSubTopic",
        countQuery = "select count(productGrade) from ProductGrade productGrade"
    )
    Page<ProductGrade> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select productGrade from ProductGrade productGrade left join fetch productGrade.uom left join fetch productGrade.dashboardSubTopic"
    )
    List<ProductGrade> findAllWithToOneRelationships();

    @Query(
        "select productGrade from ProductGrade productGrade left join fetch productGrade.uom left join fetch productGrade.dashboardSubTopic where productGrade.id =:id"
    )
    Optional<ProductGrade> findOneWithToOneRelationships(@Param("id") Long id);
}
