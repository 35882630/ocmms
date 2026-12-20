package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.SolarInverterRealtimeData;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the SolarInverterRealtimeData entity.
 */
@Repository
@JaversSpringDataAuditable
public interface SolarInverterRealtimeDataRepository extends JpaRepository<SolarInverterRealtimeData, Long> {
    default Optional<SolarInverterRealtimeData> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<SolarInverterRealtimeData> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<SolarInverterRealtimeData> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select solarInverterRealtimeData from SolarInverterRealtimeData solarInverterRealtimeData left join fetch solarInverterRealtimeData.inverter",
        countQuery = "select count(solarInverterRealtimeData) from SolarInverterRealtimeData solarInverterRealtimeData"
    )
    Page<SolarInverterRealtimeData> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select solarInverterRealtimeData from SolarInverterRealtimeData solarInverterRealtimeData left join fetch solarInverterRealtimeData.inverter"
    )
    List<SolarInverterRealtimeData> findAllWithToOneRelationships();

    @Query(
        "select solarInverterRealtimeData from SolarInverterRealtimeData solarInverterRealtimeData left join fetch solarInverterRealtimeData.inverter where solarInverterRealtimeData.id =:id"
    )
    Optional<SolarInverterRealtimeData> findOneWithToOneRelationships(@Param("id") Long id);
}
