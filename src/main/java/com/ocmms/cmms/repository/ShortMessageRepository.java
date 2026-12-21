package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.ShortMessage;
import com.ocmms.cmms.domain.enumeration.MessageType;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the ShortMessage entity.
 */
@Repository
@JaversSpringDataAuditable
public interface ShortMessageRepository extends JpaRepository<ShortMessage, Long>, JpaSpecificationExecutor<ShortMessage> {
    @Query(
        value = "select shortMessage from ShortMessage shortMessage " +
            "where shortMessage.enabled = true " +
            "and shortMessage.messageType in :messageTypes " +
            "and (shortMessage.startDay is null or shortMessage.startDay <= :now) " +
            "and (shortMessage.endDate is null or shortMessage.endDate >= :now)",
        countQuery = "select count(shortMessage) from ShortMessage shortMessage " +
            "where shortMessage.enabled = true " +
            "and shortMessage.messageType in :messageTypes " +
            "and (shortMessage.startDay is null or shortMessage.startDay <= :now) " +
            "and (shortMessage.endDate is null or shortMessage.endDate >= :now)"
    )
    Page<ShortMessage> findActivePublicMessages(
        @Param("messageTypes") List<MessageType> messageTypes,
        @Param("now") ZonedDateTime now,
        Pageable pageable
    );

    default Optional<ShortMessage> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<ShortMessage> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<ShortMessage> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select shortMessage from ShortMessage shortMessage left join fetch shortMessage.submitter left join fetch shortMessage.approver",
        countQuery = "select count(shortMessage) from ShortMessage shortMessage"
    )
    Page<ShortMessage> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select shortMessage from ShortMessage shortMessage left join fetch shortMessage.submitter left join fetch shortMessage.approver"
    )
    List<ShortMessage> findAllWithToOneRelationships();

    @Query(
        "select shortMessage from ShortMessage shortMessage left join fetch shortMessage.submitter left join fetch shortMessage.approver where shortMessage.id =:id"
    )
    Optional<ShortMessage> findOneWithToOneRelationships(@Param("id") Long id);
}
