package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.OvertimeRegister;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the OvertimeRegister entity.
 */
@Repository
@JaversSpringDataAuditable
public interface OvertimeRegisterRepository extends JpaRepository<OvertimeRegister, Long>, JpaSpecificationExecutor<OvertimeRegister> {
    default Optional<OvertimeRegister> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<OvertimeRegister> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<OvertimeRegister> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select overtimeRegister from OvertimeRegister overtimeRegister left join fetch overtimeRegister.approvedBy left join fetch overtimeRegister.confirmedBy",
        countQuery = "select count(overtimeRegister) from OvertimeRegister overtimeRegister"
    )
    Page<OvertimeRegister> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select overtimeRegister from OvertimeRegister overtimeRegister left join fetch overtimeRegister.approvedBy left join fetch overtimeRegister.confirmedBy"
    )
    List<OvertimeRegister> findAllWithToOneRelationships();

    @Query(
        "select overtimeRegister from OvertimeRegister overtimeRegister left join fetch overtimeRegister.approvedBy left join fetch overtimeRegister.confirmedBy where overtimeRegister.id =:id"
    )
    Optional<OvertimeRegister> findOneWithToOneRelationships(@Param("id") Long id);
}
