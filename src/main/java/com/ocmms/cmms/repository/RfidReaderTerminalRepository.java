package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.RfidReaderTerminal;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RfidReaderTerminal entity.
 */
@Repository
@JaversSpringDataAuditable
public interface RfidReaderTerminalRepository
    extends JpaRepository<RfidReaderTerminal, Long>, JpaSpecificationExecutor<RfidReaderTerminal>
{
    default Optional<RfidReaderTerminal> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<RfidReaderTerminal> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<RfidReaderTerminal> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select rfidReaderTerminal from RfidReaderTerminal rfidReaderTerminal left join fetch rfidReaderTerminal.warehouse left join fetch rfidReaderTerminal.functionalLocation",
        countQuery = "select count(rfidReaderTerminal) from RfidReaderTerminal rfidReaderTerminal"
    )
    Page<RfidReaderTerminal> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select rfidReaderTerminal from RfidReaderTerminal rfidReaderTerminal left join fetch rfidReaderTerminal.warehouse left join fetch rfidReaderTerminal.functionalLocation"
    )
    List<RfidReaderTerminal> findAllWithToOneRelationships();

    @Query(
        "select rfidReaderTerminal from RfidReaderTerminal rfidReaderTerminal left join fetch rfidReaderTerminal.warehouse left join fetch rfidReaderTerminal.functionalLocation where rfidReaderTerminal.id =:id"
    )
    Optional<RfidReaderTerminal> findOneWithToOneRelationships(@Param("id") Long id);
}
