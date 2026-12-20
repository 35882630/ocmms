package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.VisitorRegistration;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the VisitorRegistration entity.
 */
@Repository
@JaversSpringDataAuditable
public interface VisitorRegistrationRepository
    extends JpaRepository<VisitorRegistration, Long>, JpaSpecificationExecutor<VisitorRegistration>
{
    default Optional<VisitorRegistration> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<VisitorRegistration> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<VisitorRegistration> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select visitorRegistration from VisitorRegistration visitorRegistration left join fetch visitorRegistration.baggeNumber left join fetch visitorRegistration.host",
        countQuery = "select count(visitorRegistration) from VisitorRegistration visitorRegistration"
    )
    Page<VisitorRegistration> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select visitorRegistration from VisitorRegistration visitorRegistration left join fetch visitorRegistration.baggeNumber left join fetch visitorRegistration.host"
    )
    List<VisitorRegistration> findAllWithToOneRelationships();

    @Query(
        "select visitorRegistration from VisitorRegistration visitorRegistration left join fetch visitorRegistration.baggeNumber left join fetch visitorRegistration.host where visitorRegistration.id =:id"
    )
    Optional<VisitorRegistration> findOneWithToOneRelationships(@Param("id") Long id);
}
