package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.LotoLabelInformation;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the LotoLabelInformation entity.
 */
@Repository
@JaversSpringDataAuditable
public interface LotoLabelInformationRepository
    extends JpaRepository<LotoLabelInformation, Long>, JpaSpecificationExecutor<LotoLabelInformation>
{
    default Optional<LotoLabelInformation> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<LotoLabelInformation> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<LotoLabelInformation> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select lotoLabelInformation from LotoLabelInformation lotoLabelInformation left join fetch lotoLabelInformation.developedBy left join fetch lotoLabelInformation.reviewedBy left join fetch lotoLabelInformation.releasedBy left join fetch lotoLabelInformation.lotoGeneralInformation",
        countQuery = "select count(lotoLabelInformation) from LotoLabelInformation lotoLabelInformation"
    )
    Page<LotoLabelInformation> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select lotoLabelInformation from LotoLabelInformation lotoLabelInformation left join fetch lotoLabelInformation.developedBy left join fetch lotoLabelInformation.reviewedBy left join fetch lotoLabelInformation.releasedBy left join fetch lotoLabelInformation.lotoGeneralInformation"
    )
    List<LotoLabelInformation> findAllWithToOneRelationships();

    @Query(
        "select lotoLabelInformation from LotoLabelInformation lotoLabelInformation left join fetch lotoLabelInformation.developedBy left join fetch lotoLabelInformation.reviewedBy left join fetch lotoLabelInformation.releasedBy left join fetch lotoLabelInformation.lotoGeneralInformation where lotoLabelInformation.id =:id"
    )
    Optional<LotoLabelInformation> findOneWithToOneRelationships(@Param("id") Long id);
}
