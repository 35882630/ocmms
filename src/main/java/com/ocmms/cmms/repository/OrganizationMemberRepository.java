package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.OrganizationMember;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OrganizationMember entity.
 */
@Repository
@JaversSpringDataAuditable
public interface OrganizationMemberRepository
    extends JpaRepository<OrganizationMember, Long>, JpaSpecificationExecutor<OrganizationMember>
{
    default Optional<OrganizationMember> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<OrganizationMember> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<OrganizationMember> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select organizationMember from OrganizationMember organizationMember left join fetch organizationMember.user left join fetch organizationMember.organization",
        countQuery = "select count(organizationMember) from OrganizationMember organizationMember"
    )
    Page<OrganizationMember> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select organizationMember from OrganizationMember organizationMember left join fetch organizationMember.user left join fetch organizationMember.organization"
    )
    List<OrganizationMember> findAllWithToOneRelationships();

    @Query(
        "select organizationMember from OrganizationMember organizationMember left join fetch organizationMember.user left join fetch organizationMember.organization where organizationMember.id =:id"
    )
    Optional<OrganizationMember> findOneWithToOneRelationships(@Param("id") Long id);
}
