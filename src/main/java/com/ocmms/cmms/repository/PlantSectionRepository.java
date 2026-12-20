package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.PlantSection;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the PlantSection entity.
 */
@Repository
@JaversSpringDataAuditable
public interface PlantSectionRepository extends JpaRepository<PlantSection, Long>, JpaSpecificationExecutor<PlantSection> {
    default Optional<PlantSection> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<PlantSection> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<PlantSection> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select plantSection from PlantSection plantSection left join fetch plantSection.organization",
        countQuery = "select count(plantSection) from PlantSection plantSection"
    )
    Page<PlantSection> findAllWithToOneRelationships(Pageable pageable);

    @Query("select plantSection from PlantSection plantSection left join fetch plantSection.organization")
    List<PlantSection> findAllWithToOneRelationships();

    @Query("select plantSection from PlantSection plantSection left join fetch plantSection.organization where plantSection.id =:id")
    Optional<PlantSection> findOneWithToOneRelationships(@Param("id") Long id);
}
