package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.RewardRecognitionDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.RewardRecognition}.
 */
public interface RewardRecognitionService {
    /**
     * Save a rewardRecognition.
     *
     * @param rewardRecognitionDTO the entity to save.
     * @return the persisted entity.
     */
    RewardRecognitionDTO save(RewardRecognitionDTO rewardRecognitionDTO);

    /**
     * Updates a rewardRecognition.
     *
     * @param rewardRecognitionDTO the entity to update.
     * @return the persisted entity.
     */
    RewardRecognitionDTO update(RewardRecognitionDTO rewardRecognitionDTO);

    /**
     * Partially updates a rewardRecognition.
     *
     * @param rewardRecognitionDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<RewardRecognitionDTO> partialUpdate(RewardRecognitionDTO rewardRecognitionDTO);

    /**
     * Get all the rewardRecognitions with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<RewardRecognitionDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" rewardRecognition.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<RewardRecognitionDTO> findOne(Long id);

    /**
     * Delete the "id" rewardRecognition.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
