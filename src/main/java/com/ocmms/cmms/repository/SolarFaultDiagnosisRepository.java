package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.SolarFaultDiagnosis;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the SolarFaultDiagnosis entity.
 */
@Repository
@JaversSpringDataAuditable
public interface SolarFaultDiagnosisRepository
    extends JpaRepository<SolarFaultDiagnosis, Long>, JpaSpecificationExecutor<SolarFaultDiagnosis>
{
    default Optional<SolarFaultDiagnosis> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<SolarFaultDiagnosis> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<SolarFaultDiagnosis> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select solarFaultDiagnosis from SolarFaultDiagnosis solarFaultDiagnosis left join fetch solarFaultDiagnosis.inverter left join fetch solarFaultDiagnosis.dcArray",
        countQuery = "select count(solarFaultDiagnosis) from SolarFaultDiagnosis solarFaultDiagnosis"
    )
    Page<SolarFaultDiagnosis> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select solarFaultDiagnosis from SolarFaultDiagnosis solarFaultDiagnosis left join fetch solarFaultDiagnosis.inverter left join fetch solarFaultDiagnosis.dcArray"
    )
    List<SolarFaultDiagnosis> findAllWithToOneRelationships();

    @Query(
        "select solarFaultDiagnosis from SolarFaultDiagnosis solarFaultDiagnosis left join fetch solarFaultDiagnosis.inverter left join fetch solarFaultDiagnosis.dcArray where solarFaultDiagnosis.id =:id"
    )
    Optional<SolarFaultDiagnosis> findOneWithToOneRelationships(@Param("id") Long id);
}
