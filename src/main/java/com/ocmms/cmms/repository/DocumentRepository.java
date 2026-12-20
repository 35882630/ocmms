package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.Document;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the Document entity.
 */
@Repository
@JaversSpringDataAuditable
public interface DocumentRepository extends JpaRepository<Document, Long>, JpaSpecificationExecutor<Document> {
    default Optional<Document> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<Document> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<Document> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select document from Document document left join fetch document.parent left join fetch document.owner",
        countQuery = "select count(document) from Document document"
    )
    Page<Document> findAllWithToOneRelationships(Pageable pageable);

    @Query("select document from Document document left join fetch document.parent left join fetch document.owner")
    List<Document> findAllWithToOneRelationships();

    @Query("select document from Document document left join fetch document.parent left join fetch document.owner where document.id =:id")
    Optional<Document> findOneWithToOneRelationships(@Param("id") Long id);
}
