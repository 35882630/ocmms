package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.LanguageTranslation;
import com.ocmms.cmms.repository.LanguageTranslationRepository;
import com.ocmms.cmms.service.LanguageTranslationService;
import com.ocmms.cmms.service.dto.LanguageTranslationDTO;
import com.ocmms.cmms.service.mapper.LanguageTranslationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.LanguageTranslation}.
 */
@Service
@Transactional
public class LanguageTranslationServiceImpl implements LanguageTranslationService {

    private static final Logger LOG = LoggerFactory.getLogger(LanguageTranslationServiceImpl.class);

    private final LanguageTranslationRepository languageTranslationRepository;

    private final LanguageTranslationMapper languageTranslationMapper;

    public LanguageTranslationServiceImpl(
        LanguageTranslationRepository languageTranslationRepository,
        LanguageTranslationMapper languageTranslationMapper
    ) {
        this.languageTranslationRepository = languageTranslationRepository;
        this.languageTranslationMapper = languageTranslationMapper;
    }

    @Override
    public LanguageTranslationDTO save(LanguageTranslationDTO languageTranslationDTO) {
        LOG.debug("Request to save LanguageTranslation : {}", languageTranslationDTO);
        LanguageTranslation languageTranslation = languageTranslationMapper.toEntity(languageTranslationDTO);
        languageTranslation = languageTranslationRepository.save(languageTranslation);
        return languageTranslationMapper.toDto(languageTranslation);
    }

    @Override
    public LanguageTranslationDTO update(LanguageTranslationDTO languageTranslationDTO) {
        LOG.debug("Request to update LanguageTranslation : {}", languageTranslationDTO);
        LanguageTranslation languageTranslation = languageTranslationMapper.toEntity(languageTranslationDTO);
        languageTranslation.setIsPersisted();
        languageTranslation = languageTranslationRepository.save(languageTranslation);
        return languageTranslationMapper.toDto(languageTranslation);
    }

    @Override
    public Optional<LanguageTranslationDTO> partialUpdate(LanguageTranslationDTO languageTranslationDTO) {
        LOG.debug("Request to partially update LanguageTranslation : {}", languageTranslationDTO);

        return languageTranslationRepository
            .findById(languageTranslationDTO.getId())
            .map(existingLanguageTranslation -> {
                languageTranslationMapper.partialUpdate(existingLanguageTranslation, languageTranslationDTO);

                return existingLanguageTranslation;
            })
            .map(languageTranslationRepository::save)
            .map(languageTranslationMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<LanguageTranslationDTO> findOne(Long id) {
        LOG.debug("Request to get LanguageTranslation : {}", id);
        return languageTranslationRepository.findById(id).map(languageTranslationMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete LanguageTranslation : {}", id);
        languageTranslationRepository.deleteById(id);
    }
}
