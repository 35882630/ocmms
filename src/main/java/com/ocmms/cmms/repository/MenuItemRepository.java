package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.MenuItem;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the MenuItem entity.
 */
@Repository
@JaversSpringDataAuditable
public interface MenuItemRepository extends JpaRepository<MenuItem, Long>, JpaSpecificationExecutor<MenuItem> {
    default Optional<MenuItem> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<MenuItem> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<MenuItem> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select menuItem from MenuItem menuItem left join fetch menuItem.menuItem",
        countQuery = "select count(menuItem) from MenuItem menuItem"
    )
    Page<MenuItem> findAllWithToOneRelationships(Pageable pageable);

    @Query("select menuItem from MenuItem menuItem left join fetch menuItem.menuItem")
    List<MenuItem> findAllWithToOneRelationships();

    @Query("select menuItem from MenuItem menuItem left join fetch menuItem.menuItem where menuItem.id =:id")
    Optional<MenuItem> findOneWithToOneRelationships(@Param("id") Long id);
}
