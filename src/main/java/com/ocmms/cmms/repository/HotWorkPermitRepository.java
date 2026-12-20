package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.HotWorkPermit;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the HotWorkPermit entity.
 */
@Repository
@JaversSpringDataAuditable
public interface HotWorkPermitRepository extends JpaRepository<HotWorkPermit, Long> {
    default Optional<HotWorkPermit> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<HotWorkPermit> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<HotWorkPermit> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select hotWorkPermit from HotWorkPermit hotWorkPermit left join fetch hotWorkPermit.workPermit",
        countQuery = "select count(hotWorkPermit) from HotWorkPermit hotWorkPermit"
    )
    Page<HotWorkPermit> findAllWithToOneRelationships(Pageable pageable);

    @Query("select hotWorkPermit from HotWorkPermit hotWorkPermit left join fetch hotWorkPermit.workPermit")
    List<HotWorkPermit> findAllWithToOneRelationships();

    @Query("select hotWorkPermit from HotWorkPermit hotWorkPermit left join fetch hotWorkPermit.workPermit where hotWorkPermit.id =:id")
    Optional<HotWorkPermit> findOneWithToOneRelationships(@Param("id") Long id);
}
