package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.WorkPermitApproval;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the WorkPermitApproval entity.
 */
@Repository
@JaversSpringDataAuditable
public interface WorkPermitApprovalRepository extends JpaRepository<WorkPermitApproval, Long> {
    Page<WorkPermitApproval> findAllByReviewer_User_LoginAndStatus(
        @Param("login") String login,
        @Param("status") com.ocmms.cmms.domain.enumeration.PermitApprovalStatus status,
        Pageable pageable
    );

    default Optional<WorkPermitApproval> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<WorkPermitApproval> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<WorkPermitApproval> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select workPermitApproval from WorkPermitApproval workPermitApproval left join fetch workPermitApproval.workPermit left join fetch workPermitApproval.reviewer left join fetch workPermitApproval.actionBy",
        countQuery = "select count(workPermitApproval) from WorkPermitApproval workPermitApproval"
    )
    Page<WorkPermitApproval> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select workPermitApproval from WorkPermitApproval workPermitApproval left join fetch workPermitApproval.workPermit left join fetch workPermitApproval.reviewer left join fetch workPermitApproval.actionBy"
    )
    List<WorkPermitApproval> findAllWithToOneRelationships();

    @Query(
        "select workPermitApproval from WorkPermitApproval workPermitApproval left join fetch workPermitApproval.workPermit left join fetch workPermitApproval.reviewer left join fetch workPermitApproval.actionBy where workPermitApproval.id =:id"
    )
    Optional<WorkPermitApproval> findOneWithToOneRelationships(@Param("id") Long id);
}
