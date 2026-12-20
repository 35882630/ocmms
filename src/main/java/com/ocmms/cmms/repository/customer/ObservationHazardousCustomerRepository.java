package com.ocmms.cmms.repository.customer;

import com.ocmms.cmms.domain.ObservationHazardous;
import com.ocmms.cmms.domain.enumeration.IncidentSeverity;
import com.ocmms.cmms.domain.enumeration.ObservationStatus;
import java.time.ZonedDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ObservationHazardousCustomerRepository
    extends PagingAndSortingRepository<ObservationHazardous, Long>, CrudRepository<ObservationHazardous, Long>
{
    @Query(
        "SELECT COUNT(DISTINCT sa.submitter.id) FROM ObservationHazardous sa " +
            "WHERE sa.observationDateTime BETWEEN :start AND :end AND sa.severity = :severity"
    )
    long countRaiseObservationHazardousPersonnel(
        @Param("start") ZonedDateTime start,
        @Param("end") ZonedDateTime end,
        @Param("severity") IncidentSeverity severity
    );

    List<ObservationHazardous> findBySeverityAndActualCompletionTimeAfterOrStatusIsNot(
        IncidentSeverity severity,
        ZonedDateTime completionDateAfter,
        ObservationStatus status
    );
}
