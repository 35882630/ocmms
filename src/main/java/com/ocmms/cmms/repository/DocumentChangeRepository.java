package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.DocumentChange;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the DocumentChange entity.
 */
@Repository
@JaversSpringDataAuditable
public interface DocumentChangeRepository extends JpaRepository<DocumentChange, Long>, JpaSpecificationExecutor<DocumentChange> {
    default Optional<DocumentChange> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<DocumentChange> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<DocumentChange> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select documentChange from DocumentChange documentChange left join fetch documentChange.document left join fetch documentChange.documentVersion left join fetch documentChange.changedBy",
        countQuery = "select count(documentChange) from DocumentChange documentChange"
    )
    Page<DocumentChange> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select documentChange from DocumentChange documentChange left join fetch documentChange.document left join fetch documentChange.documentVersion left join fetch documentChange.changedBy"
    )
    List<DocumentChange> findAllWithToOneRelationships();

    @Query(
        "select documentChange from DocumentChange documentChange left join fetch documentChange.document left join fetch documentChange.documentVersion left join fetch documentChange.changedBy where documentChange.id =:id"
    )
    Optional<DocumentChange> findOneWithToOneRelationships(@Param("id") Long id);
}
