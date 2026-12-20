package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.SolarDcArrayRealtimeData;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the SolarDcArrayRealtimeData entity.
 */
@Repository
@JaversSpringDataAuditable
public interface SolarDcArrayRealtimeDataRepository extends JpaRepository<SolarDcArrayRealtimeData, Long> {
    default Optional<SolarDcArrayRealtimeData> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<SolarDcArrayRealtimeData> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<SolarDcArrayRealtimeData> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select solarDcArrayRealtimeData from SolarDcArrayRealtimeData solarDcArrayRealtimeData left join fetch solarDcArrayRealtimeData.dcArray",
        countQuery = "select count(solarDcArrayRealtimeData) from SolarDcArrayRealtimeData solarDcArrayRealtimeData"
    )
    Page<SolarDcArrayRealtimeData> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select solarDcArrayRealtimeData from SolarDcArrayRealtimeData solarDcArrayRealtimeData left join fetch solarDcArrayRealtimeData.dcArray"
    )
    List<SolarDcArrayRealtimeData> findAllWithToOneRelationships();

    @Query(
        "select solarDcArrayRealtimeData from SolarDcArrayRealtimeData solarDcArrayRealtimeData left join fetch solarDcArrayRealtimeData.dcArray where solarDcArrayRealtimeData.id =:id"
    )
    Optional<SolarDcArrayRealtimeData> findOneWithToOneRelationships(@Param("id") Long id);
}
