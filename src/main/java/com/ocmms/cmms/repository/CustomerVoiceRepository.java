package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.CustomerVoice;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the CustomerVoice entity.
 */
@Repository
@JaversSpringDataAuditable
public interface CustomerVoiceRepository extends JpaRepository<CustomerVoice, Long>, JpaSpecificationExecutor<CustomerVoice> {
    default Optional<CustomerVoice> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<CustomerVoice> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<CustomerVoice> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select customerVoice from CustomerVoice customerVoice left join fetch customerVoice.uom left join fetch customerVoice.dashboardSubTopic",
        countQuery = "select count(customerVoice) from CustomerVoice customerVoice"
    )
    Page<CustomerVoice> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select customerVoice from CustomerVoice customerVoice left join fetch customerVoice.uom left join fetch customerVoice.dashboardSubTopic"
    )
    List<CustomerVoice> findAllWithToOneRelationships();

    @Query(
        "select customerVoice from CustomerVoice customerVoice left join fetch customerVoice.uom left join fetch customerVoice.dashboardSubTopic where customerVoice.id =:id"
    )
    Optional<CustomerVoice> findOneWithToOneRelationships(@Param("id") Long id);
}
