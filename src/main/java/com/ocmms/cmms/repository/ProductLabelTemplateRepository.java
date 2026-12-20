package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProductLabelTemplate;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProductLabelTemplate entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProductLabelTemplateRepository
    extends JpaRepository<ProductLabelTemplate, Long>, JpaSpecificationExecutor<ProductLabelTemplate>
{
    default Optional<ProductLabelTemplate> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProductLabelTemplate> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProductLabelTemplate> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select productLabelTemplate from ProductLabelTemplate productLabelTemplate left join fetch productLabelTemplate.developedBy left join fetch productLabelTemplate.approvedBy left join fetch productLabelTemplate.organization",
        countQuery = "select count(productLabelTemplate) from ProductLabelTemplate productLabelTemplate"
    )
    Page<ProductLabelTemplate> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select productLabelTemplate from ProductLabelTemplate productLabelTemplate left join fetch productLabelTemplate.developedBy left join fetch productLabelTemplate.approvedBy left join fetch productLabelTemplate.organization"
    )
    List<ProductLabelTemplate> findAllWithToOneRelationships();

    @Query(
        "select productLabelTemplate from ProductLabelTemplate productLabelTemplate left join fetch productLabelTemplate.developedBy left join fetch productLabelTemplate.approvedBy left join fetch productLabelTemplate.organization where productLabelTemplate.id =:id"
    )
    Optional<ProductLabelTemplate> findOneWithToOneRelationships(@Param("id") Long id);
}
