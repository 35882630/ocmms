package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ProcurementInformation;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ProcurementInformation entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ProcurementInformationRepository
    extends JpaRepository<ProcurementInformation, Long>, JpaSpecificationExecutor<ProcurementInformation>
{
    default Optional<ProcurementInformation> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ProcurementInformation> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ProcurementInformation> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select procurementInformation from ProcurementInformation procurementInformation left join fetch procurementInformation.requester left join fetch procurementInformation.materialInventory left join fetch procurementInformation.currency left join fetch procurementInformation.purchaseRequestPriority left join fetch procurementInformation.purchaseRequestCategory left join fetch procurementInformation.supplier",
        countQuery = "select count(procurementInformation) from ProcurementInformation procurementInformation"
    )
    Page<ProcurementInformation> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select procurementInformation from ProcurementInformation procurementInformation left join fetch procurementInformation.requester left join fetch procurementInformation.materialInventory left join fetch procurementInformation.currency left join fetch procurementInformation.purchaseRequestPriority left join fetch procurementInformation.purchaseRequestCategory left join fetch procurementInformation.supplier"
    )
    List<ProcurementInformation> findAllWithToOneRelationships();

    @Query(
        "select procurementInformation from ProcurementInformation procurementInformation left join fetch procurementInformation.requester left join fetch procurementInformation.materialInventory left join fetch procurementInformation.currency left join fetch procurementInformation.purchaseRequestPriority left join fetch procurementInformation.purchaseRequestCategory left join fetch procurementInformation.supplier where procurementInformation.id =:id"
    )
    Optional<ProcurementInformation> findOneWithToOneRelationships(@Param("id") Long id);
}
