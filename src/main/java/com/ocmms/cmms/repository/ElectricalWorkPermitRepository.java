package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ElectricalWorkPermit;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ElectricalWorkPermit entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ElectricalWorkPermitRepository extends JpaRepository<ElectricalWorkPermit, Long> {
    default Optional<ElectricalWorkPermit> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ElectricalWorkPermit> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ElectricalWorkPermit> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select electricalWorkPermit from ElectricalWorkPermit electricalWorkPermit left join fetch electricalWorkPermit.workPermit",
        countQuery = "select count(electricalWorkPermit) from ElectricalWorkPermit electricalWorkPermit"
    )
    Page<ElectricalWorkPermit> findAllWithToOneRelationships(Pageable pageable);

    @Query("select electricalWorkPermit from ElectricalWorkPermit electricalWorkPermit left join fetch electricalWorkPermit.workPermit")
    List<ElectricalWorkPermit> findAllWithToOneRelationships();

    @Query(
        "select electricalWorkPermit from ElectricalWorkPermit electricalWorkPermit left join fetch electricalWorkPermit.workPermit where electricalWorkPermit.id =:id"
    )
    Optional<ElectricalWorkPermit> findOneWithToOneRelationships(@Param("id") Long id);
}
