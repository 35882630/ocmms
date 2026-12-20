package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.RegulatoryType;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RegulatoryType entity.
 */
@Repository
@JaversSpringDataAuditable
public interface RegulatoryTypeRepository extends JpaRepository<RegulatoryType, Long>, JpaSpecificationExecutor<RegulatoryType> {
    default Optional<RegulatoryType> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<RegulatoryType> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<RegulatoryType> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select regulatoryType from RegulatoryType regulatoryType left join fetch regulatoryType.parentType",
        countQuery = "select count(regulatoryType) from RegulatoryType regulatoryType"
    )
    Page<RegulatoryType> findAllWithToOneRelationships(Pageable pageable);

    @Query("select regulatoryType from RegulatoryType regulatoryType left join fetch regulatoryType.parentType")
    List<RegulatoryType> findAllWithToOneRelationships();

    @Query(
        "select regulatoryType from RegulatoryType regulatoryType left join fetch regulatoryType.parentType where regulatoryType.id =:id"
    )
    Optional<RegulatoryType> findOneWithToOneRelationships(@Param("id") Long id);
}
