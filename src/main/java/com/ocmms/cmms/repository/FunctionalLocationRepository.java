package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.FunctionalLocation;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the FunctionalLocation entity.
 */
@Repository
@JaversSpringDataAuditable
public interface FunctionalLocationRepository
    extends JpaRepository<FunctionalLocation, Long>, JpaSpecificationExecutor<FunctionalLocation>
{
    default Optional<FunctionalLocation> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<FunctionalLocation> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<FunctionalLocation> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select functionalLocation from FunctionalLocation functionalLocation left join fetch functionalLocation.abcIndicator left join fetch functionalLocation.organization left join fetch functionalLocation.plantSection left join fetch functionalLocation.plantLocation left join fetch functionalLocation.owner left join fetch functionalLocation.parentLocation",
        countQuery = "select count(functionalLocation) from FunctionalLocation functionalLocation"
    )
    Page<FunctionalLocation> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select functionalLocation from FunctionalLocation functionalLocation left join fetch functionalLocation.abcIndicator left join fetch functionalLocation.organization left join fetch functionalLocation.plantSection left join fetch functionalLocation.plantLocation left join fetch functionalLocation.owner left join fetch functionalLocation.parentLocation"
    )
    List<FunctionalLocation> findAllWithToOneRelationships();

    @Query(
        "select functionalLocation from FunctionalLocation functionalLocation left join fetch functionalLocation.abcIndicator left join fetch functionalLocation.organization left join fetch functionalLocation.plantSection left join fetch functionalLocation.plantLocation left join fetch functionalLocation.owner left join fetch functionalLocation.parentLocation where functionalLocation.id =:id"
    )
    Optional<FunctionalLocation> findOneWithToOneRelationships(@Param("id") Long id);
}
