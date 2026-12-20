package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.PlantLocation;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the PlantLocation entity.
 */
@Repository
@JaversSpringDataAuditable
public interface PlantLocationRepository extends JpaRepository<PlantLocation, Long>, JpaSpecificationExecutor<PlantLocation> {
    default Optional<PlantLocation> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<PlantLocation> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<PlantLocation> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select plantLocation from PlantLocation plantLocation left join fetch plantLocation.organization",
        countQuery = "select count(plantLocation) from PlantLocation plantLocation"
    )
    Page<PlantLocation> findAllWithToOneRelationships(Pageable pageable);

    @Query("select plantLocation from PlantLocation plantLocation left join fetch plantLocation.organization")
    List<PlantLocation> findAllWithToOneRelationships();

    @Query("select plantLocation from PlantLocation plantLocation left join fetch plantLocation.organization where plantLocation.id =:id")
    Optional<PlantLocation> findOneWithToOneRelationships(@Param("id") Long id);
}
