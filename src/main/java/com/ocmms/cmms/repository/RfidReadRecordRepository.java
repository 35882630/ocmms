package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.RfidReadRecord;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RfidReadRecord entity.
 */
@Repository
@JaversSpringDataAuditable
public interface RfidReadRecordRepository extends JpaRepository<RfidReadRecord, Long>, JpaSpecificationExecutor<RfidReadRecord> {
    default Optional<RfidReadRecord> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<RfidReadRecord> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<RfidReadRecord> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select rfidReadRecord from RfidReadRecord rfidReadRecord left join fetch rfidReadRecord.rfidTag left join fetch rfidReadRecord.functionalLocationAtRead left join fetch rfidReadRecord.warehouseAtRead left join fetch rfidReadRecord.terminal left join fetch rfidReadRecord.equipment left join fetch rfidReadRecord.member left join fetch rfidReadRecord.accessControlDoor",
        countQuery = "select count(rfidReadRecord) from RfidReadRecord rfidReadRecord"
    )
    Page<RfidReadRecord> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select rfidReadRecord from RfidReadRecord rfidReadRecord left join fetch rfidReadRecord.rfidTag left join fetch rfidReadRecord.functionalLocationAtRead left join fetch rfidReadRecord.warehouseAtRead left join fetch rfidReadRecord.terminal left join fetch rfidReadRecord.equipment left join fetch rfidReadRecord.member left join fetch rfidReadRecord.accessControlDoor"
    )
    List<RfidReadRecord> findAllWithToOneRelationships();

    @Query(
        "select rfidReadRecord from RfidReadRecord rfidReadRecord left join fetch rfidReadRecord.rfidTag left join fetch rfidReadRecord.functionalLocationAtRead left join fetch rfidReadRecord.warehouseAtRead left join fetch rfidReadRecord.terminal left join fetch rfidReadRecord.equipment left join fetch rfidReadRecord.member left join fetch rfidReadRecord.accessControlDoor where rfidReadRecord.id =:id"
    )
    Optional<RfidReadRecord> findOneWithToOneRelationships(@Param("id") Long id);
}
