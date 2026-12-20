package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.DocumentAccess;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DocumentAccess entity.
 */
@Repository
@JaversSpringDataAuditable
public interface DocumentAccessRepository extends JpaRepository<DocumentAccess, Long> {
    default Optional<DocumentAccess> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<DocumentAccess> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<DocumentAccess> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select documentAccess from DocumentAccess documentAccess left join fetch documentAccess.document left join fetch documentAccess.member left join fetch documentAccess.grantedBy",
        countQuery = "select count(documentAccess) from DocumentAccess documentAccess"
    )
    Page<DocumentAccess> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select documentAccess from DocumentAccess documentAccess left join fetch documentAccess.document left join fetch documentAccess.member left join fetch documentAccess.grantedBy"
    )
    List<DocumentAccess> findAllWithToOneRelationships();

    @Query(
        "select documentAccess from DocumentAccess documentAccess left join fetch documentAccess.document left join fetch documentAccess.member left join fetch documentAccess.grantedBy where documentAccess.id =:id"
    )
    Optional<DocumentAccess> findOneWithToOneRelationships(@Param("id") Long id);
}
