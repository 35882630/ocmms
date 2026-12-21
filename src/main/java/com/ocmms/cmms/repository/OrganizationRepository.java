package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.Organization;
import jakarta.persistence.LockModeType;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Organization entity.
 */
@Repository
@JaversSpringDataAuditable
public interface OrganizationRepository extends JpaRepository<Organization, Long>, JpaSpecificationExecutor<Organization> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("select organization from Organization organization where organization.id = :id")
    Optional<Organization> findForHierarchyUpdate(@Param("id") Long id);

    default Optional<Organization> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Organization> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Organization> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select organization from Organization organization left join fetch organization.parentOrganization",
        countQuery = "select count(organization) from Organization organization"
    )
    Page<Organization> findAllWithToOneRelationships(Pageable pageable);

    @Query("select organization from Organization organization left join fetch organization.parentOrganization")
    List<Organization> findAllWithToOneRelationships();

    @Query("select organization from Organization organization left join fetch organization.parentOrganization where organization.id =:id")
    Optional<Organization> findOneWithToOneRelationships(@Param("id") Long id);
}
