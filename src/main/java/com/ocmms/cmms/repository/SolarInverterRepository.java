package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.SolarInverter;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the SolarInverter entity.
 */
@Repository
@JaversSpringDataAuditable
public interface SolarInverterRepository extends JpaRepository<SolarInverter, Long>, JpaSpecificationExecutor<SolarInverter> {
    default Optional<SolarInverter> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<SolarInverter> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<SolarInverter> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select solarInverter from SolarInverter solarInverter left join fetch solarInverter.station",
        countQuery = "select count(solarInverter) from SolarInverter solarInverter"
    )
    Page<SolarInverter> findAllWithToOneRelationships(Pageable pageable);

    @Query("select solarInverter from SolarInverter solarInverter left join fetch solarInverter.station")
    List<SolarInverter> findAllWithToOneRelationships();

    @Query("select solarInverter from SolarInverter solarInverter left join fetch solarInverter.station where solarInverter.id =:id")
    Optional<SolarInverter> findOneWithToOneRelationships(@Param("id") Long id);
}
