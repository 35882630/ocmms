package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.RadiationWorkPermit;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RadiationWorkPermit entity.
 */
@Repository
@JaversSpringDataAuditable
public interface RadiationWorkPermitRepository extends JpaRepository<RadiationWorkPermit, Long> {
    default Optional<RadiationWorkPermit> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<RadiationWorkPermit> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<RadiationWorkPermit> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select radiationWorkPermit from RadiationWorkPermit radiationWorkPermit left join fetch radiationWorkPermit.workPermit",
        countQuery = "select count(radiationWorkPermit) from RadiationWorkPermit radiationWorkPermit"
    )
    Page<RadiationWorkPermit> findAllWithToOneRelationships(Pageable pageable);

    @Query("select radiationWorkPermit from RadiationWorkPermit radiationWorkPermit left join fetch radiationWorkPermit.workPermit")
    List<RadiationWorkPermit> findAllWithToOneRelationships();

    @Query(
        "select radiationWorkPermit from RadiationWorkPermit radiationWorkPermit left join fetch radiationWorkPermit.workPermit where radiationWorkPermit.id =:id"
    )
    Optional<RadiationWorkPermit> findOneWithToOneRelationships(@Param("id") Long id);
}
