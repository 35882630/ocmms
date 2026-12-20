package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.SolarDcArray;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the SolarDcArray entity.
 */
@Repository
@JaversSpringDataAuditable
public interface SolarDcArrayRepository extends JpaRepository<SolarDcArray, Long> {
    default Optional<SolarDcArray> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<SolarDcArray> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<SolarDcArray> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select solarDcArray from SolarDcArray solarDcArray left join fetch solarDcArray.inverter left join fetch solarDcArray.panelModel",
        countQuery = "select count(solarDcArray) from SolarDcArray solarDcArray"
    )
    Page<SolarDcArray> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select solarDcArray from SolarDcArray solarDcArray left join fetch solarDcArray.inverter left join fetch solarDcArray.panelModel"
    )
    List<SolarDcArray> findAllWithToOneRelationships();

    @Query(
        "select solarDcArray from SolarDcArray solarDcArray left join fetch solarDcArray.inverter left join fetch solarDcArray.panelModel where solarDcArray.id =:id"
    )
    Optional<SolarDcArray> findOneWithToOneRelationships(@Param("id") Long id);
}
