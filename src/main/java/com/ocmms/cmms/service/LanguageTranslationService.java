package com.ocmms.cmms.service;

import com.ocmms.cmms.service.dto.LanguageTranslationDTO;
import java.util.Optional;

/**
 * Service Interface for managing {@link com.ocmms.cmms.domain.LanguageTranslation}.
 */
public interface LanguageTranslationService {
    /**
     * Save a languageTranslation.
     *
     * @param languageTranslationDTO the entity to save.
     * @return the persisted entity.
     */
    LanguageTranslationDTO save(LanguageTranslationDTO languageTranslationDTO);

    /**
     * Updates a languageTranslation.
     *
     * @param languageTranslationDTO the entity to update.
     * @return the persisted entity.
     */
    LanguageTranslationDTO update(LanguageTranslationDTO languageTranslationDTO);

    /**
     * Partially updates a languageTranslation.
     *
     * @param languageTranslationDTO the entity to update partially.
     * @return the persisted entity.
     */
    Optional<LanguageTranslationDTO> partialUpdate(LanguageTranslationDTO languageTranslationDTO);

    /**
     * Get the "id" languageTranslation.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    Optional<LanguageTranslationDTO> findOne(Long id);

    /**
     * Delete the "id" languageTranslation.
     *
     * @param id the id of the entity.
     */
    void delete(Long id);
}
