package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.SolarGenerationHistory;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the SolarGenerationHistory entity.
 */
@Repository
@JaversSpringDataAuditable
public interface SolarGenerationHistoryRepository
    extends JpaRepository<SolarGenerationHistory, Long>, JpaSpecificationExecutor<SolarGenerationHistory>
{
    default Optional<SolarGenerationHistory> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<SolarGenerationHistory> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<SolarGenerationHistory> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select solarGenerationHistory from SolarGenerationHistory solarGenerationHistory left join fetch solarGenerationHistory.inverter",
        countQuery = "select count(solarGenerationHistory) from SolarGenerationHistory solarGenerationHistory"
    )
    Page<SolarGenerationHistory> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select solarGenerationHistory from SolarGenerationHistory solarGenerationHistory left join fetch solarGenerationHistory.inverter"
    )
    List<SolarGenerationHistory> findAllWithToOneRelationships();

    @Query(
        "select solarGenerationHistory from SolarGenerationHistory solarGenerationHistory left join fetch solarGenerationHistory.inverter where solarGenerationHistory.id =:id"
    )
    Optional<SolarGenerationHistory> findOneWithToOneRelationships(@Param("id") Long id);
}
