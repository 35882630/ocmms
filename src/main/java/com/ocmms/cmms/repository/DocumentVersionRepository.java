package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.DocumentVersion;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DocumentVersion entity.
 */
@Repository
@JaversSpringDataAuditable
public interface DocumentVersionRepository extends JpaRepository<DocumentVersion, Long>, JpaSpecificationExecutor<DocumentVersion> {
    default Optional<DocumentVersion> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<DocumentVersion> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<DocumentVersion> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select documentVersion from DocumentVersion documentVersion left join fetch documentVersion.document left join fetch documentVersion.uploadedBy",
        countQuery = "select count(documentVersion) from DocumentVersion documentVersion"
    )
    Page<DocumentVersion> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select documentVersion from DocumentVersion documentVersion left join fetch documentVersion.document left join fetch documentVersion.uploadedBy"
    )
    List<DocumentVersion> findAllWithToOneRelationships();

    @Query(
        "select documentVersion from DocumentVersion documentVersion left join fetch documentVersion.document left join fetch documentVersion.uploadedBy where documentVersion.id =:id"
    )
    Optional<DocumentVersion> findOneWithToOneRelationships(@Param("id") Long id);
}
