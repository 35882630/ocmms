package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ShiftAssignment;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ShiftAssignment entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ShiftAssignmentRepository extends JpaRepository<ShiftAssignment, Long>, JpaSpecificationExecutor<ShiftAssignment> {
    default Optional<ShiftAssignment> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ShiftAssignment> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ShiftAssignment> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select shiftAssignment from ShiftAssignment shiftAssignment left join fetch shiftAssignment.schedule left join fetch shiftAssignment.member",
        countQuery = "select count(shiftAssignment) from ShiftAssignment shiftAssignment"
    )
    Page<ShiftAssignment> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select shiftAssignment from ShiftAssignment shiftAssignment left join fetch shiftAssignment.schedule left join fetch shiftAssignment.member"
    )
    List<ShiftAssignment> findAllWithToOneRelationships();

    @Query(
        "select shiftAssignment from ShiftAssignment shiftAssignment left join fetch shiftAssignment.schedule left join fetch shiftAssignment.member where shiftAssignment.id =:id"
    )
    Optional<ShiftAssignment> findOneWithToOneRelationships(@Param("id") Long id);
}
