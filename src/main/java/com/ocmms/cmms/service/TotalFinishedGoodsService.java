package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.TotalFinishedGoodsDTO;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.TotalFinishedGoods}.
 */
public interface TotalFinishedGoodsService {
    /**
     * Save a totalFinishedGoods.
     *
     * @param totalFinishedGoodsDTO the entity to save.
     * @return the persisted entity.
     */
    TotalFinishedGoodsDTO save(TotalFinishedGoodsDTO totalFinishedGoodsDTO);

    /**
     * Updates a totalFinishedGoods.
     *
     * @param totalFinishedGoodsDTO the entity to update.
     * @return the persisted entity.
     */
    TotalFinishedGoodsDTO update(TotalFinishedGoodsDTO totalFinishedGoodsDTO);

    /**
     * Partially updates a totalFinishedGoods.
     *
     * @param totalFinishedGoodsDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<TotalFinishedGoodsDTO> partialUpdate(TotalFinishedGoodsDTO totalFinishedGoodsDTO);

    /**
     * Get all the totalFinishedGoodses with eager load of many-to-many relationships.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    Page<TotalFinishedGoodsDTO> findAllWithEagerRelationships(Pageable pageable);

    /**
     * Get the "id" totalFinishedGoods.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<TotalFinishedGoodsDTO> findOne(Long id);

    /**
     * Delete the "id" totalFinishedGoods.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
