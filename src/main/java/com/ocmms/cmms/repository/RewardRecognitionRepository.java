package com.ocmms.cmms.repository;

import com.ocmms.cmms.domain.RewardRecognition;
import java.util.List;
import java.util.Optional;
import org.javers.spring.annotation.JaversSpringDataAuditable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

/**
 * Spring Data JPA repository for the RewardRecognition entity.
 */
@Repository
@JaversSpringDataAuditable
public interface RewardRecognitionRepository extends JpaRepository<RewardRecognition, Long>, JpaSpecificationExecutor<RewardRecognition> {
    default Optional<RewardRecognition> findOneWithEagerRelationships(Long id) {
        return this.findOneWithToOneRelationships(id);
    }

    default List<RewardRecognition> findAllWithEagerRelationships() {
        return this.findAllWithToOneRelationships();
    }

    default Page<RewardRecognition> findAllWithEagerRelationships(Pageable pageable) {
        return this.findAllWithToOneRelationships(pageable);
    }

    @Query(
        value = "select rewardRecognition from RewardRecognition rewardRecognition left join fetch rewardRecognition.member left join fetch rewardRecognition.release",
        countQuery = "select count(rewardRecognition) from RewardRecognition rewardRecognition"
    )
    Page<RewardRecognition> findAllWithToOneRelationships(Pageable pageable);

    @Query(
        "select rewardRecognition from RewardRecognition rewardRecognition left join fetch rewardRecognition.member left join fetch rewardRecognition.release"
    )
    List<RewardRecognition> findAllWithToOneRelationships();

    @Query(
        "select rewardRecognition from RewardRecognition rewardRecognition left join fetch rewardRecognition.member left join fetch rewardRecognition.release where rewardRecognition.id =:id"
    )
    Optional<RewardRecognition> findOneWithToOneRelationships(@Param("id") Long id);
}
