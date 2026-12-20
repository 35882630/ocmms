package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.LowTemperatureWorkPermit;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the LowTemperatureWorkPermit entity.
 */
@Repository
@JaversSpringDataAuditable
public interface LowTemperatureWorkPermitRepository extends JpaRepository<LowTemperatureWorkPermit, Long> {
    default Optional<LowTemperatureWorkPermit> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<LowTemperatureWorkPermit> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<LowTemperatureWorkPermit> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select lowTemperatureWorkPermit from LowTemperatureWorkPermit lowTemperatureWorkPermit left join fetch lowTemperatureWorkPermit.workPermit",
        countQuery = "select count(lowTemperatureWorkPermit) from LowTemperatureWorkPermit lowTemperatureWorkPermit"
    )
    Page<LowTemperatureWorkPermit> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select lowTemperatureWorkPermit from LowTemperatureWorkPermit lowTemperatureWorkPermit left join fetch lowTemperatureWorkPermit.workPermit"
    )
    List<LowTemperatureWorkPermit> findAllWithToOneRelationships();

    @Query(
        "select lowTemperatureWorkPermit from LowTemperatureWorkPermit lowTemperatureWorkPermit left join fetch lowTemperatureWorkPermit.workPermit where lowTemperatureWorkPermit.id =:id"
    )
    Optional<LowTemperatureWorkPermit> findOneWithToOneRelationships(@Param("id") Long id);
}
