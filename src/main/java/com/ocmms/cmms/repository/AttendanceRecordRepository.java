package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.AttendanceRecord;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the AttendanceRecord entity.
 */
@Repository
@JaversSpringDataAuditable
public interface AttendanceRecordRepository extends JpaRepository<AttendanceRecord, Long>, JpaSpecificationExecutor<AttendanceRecord> {
    default Optional<AttendanceRecord> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<AttendanceRecord> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<AttendanceRecord> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select attendanceRecord from AttendanceRecord attendanceRecord left join fetch attendanceRecord.member left join fetch attendanceRecord.shiftAssignment left join fetch attendanceRecord.leaveRequest left join fetch attendanceRecord.checkInRead left join fetch attendanceRecord.checkOutRead",
        countQuery = "select count(attendanceRecord) from AttendanceRecord attendanceRecord"
    )
    Page<AttendanceRecord> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select attendanceRecord from AttendanceRecord attendanceRecord left join fetch attendanceRecord.member left join fetch attendanceRecord.shiftAssignment left join fetch attendanceRecord.leaveRequest left join fetch attendanceRecord.checkInRead left join fetch attendanceRecord.checkOutRead"
    )
    List<AttendanceRecord> findAllWithToOneRelationships();

    @Query(
        "select attendanceRecord from AttendanceRecord attendanceRecord left join fetch attendanceRecord.member left join fetch attendanceRecord.shiftAssignment left join fetch attendanceRecord.leaveRequest left join fetch attendanceRecord.checkInRead left join fetch attendanceRecord.checkOutRead where attendanceRecord.id =:id"
    )
    Optional<AttendanceRecord> findOneWithToOneRelationships(@Param("id") Long id);
}
