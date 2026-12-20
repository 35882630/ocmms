package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.IncidentCategory;
import com.ocmms.cmms.repository.IncidentCategoryRepository;
import com.ocmms.cmms.service.IncidentCategoryService;
import com.ocmms.cmms.service.dto.IncidentCategoryDTO;
import com.ocmms.cmms.service.mapper.IncidentCategoryMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.IncidentCategory}.
 */
@Service
@Transactional
public class IncidentCategoryServiceImpl implements IncidentCategoryService {

    private static final Logger LOG = LoggerFactory.getLogger(IncidentCategoryServiceImpl.class);

    private final IncidentCategoryRepository incidentCategoryRepository;

    private final IncidentCategoryMapper incidentCategoryMapper;

    public IncidentCategoryServiceImpl(
        IncidentCategoryRepository incidentCategoryRepository,
        IncidentCategoryMapper incidentCategoryMapper
    ) {
        this.incidentCategoryRepository = incidentCategoryRepository;
        this.incidentCategoryMapper = incidentCategoryMapper;
    }

    @Override
    public IncidentCategoryDTO save(IncidentCategoryDTO incidentCategoryDTO) {
        LOG.debug("Request to save IncidentCategory : {}", incidentCategoryDTO);
        IncidentCategory incidentCategory = incidentCategoryMapper.toEntity(incidentCategoryDTO);
        incidentCategory = incidentCategoryRepository.save(incidentCategory);
        return incidentCategoryMapper.toDto(incidentCategory);
    }

    @Override
    public IncidentCategoryDTO update(IncidentCategoryDTO incidentCategoryDTO) {
        LOG.debug("Request to update IncidentCategory : {}", incidentCategoryDTO);
        IncidentCategory incidentCategory = incidentCategoryMapper.toEntity(incidentCategoryDTO);
        incidentCategory.setIsPersisted();
        incidentCategory = incidentCategoryRepository.save(incidentCategory);
        return incidentCategoryMapper.toDto(incidentCategory);
    }

    @Override
    public Optional<IncidentCategoryDTO> partialUpdate(IncidentCategoryDTO incidentCategoryDTO) {
        LOG.debug("Request to partially update IncidentCategory : {}", incidentCategoryDTO);

        return incidentCategoryRepository
            .findById(incidentCategoryDTO.getId())
            .map(existingIncidentCategory -> {
                incidentCategoryMapper.partialUpdate(existingIncidentCategory, incidentCategoryDTO);

                return existingIncidentCategory;
            })
            .map(incidentCategoryRepository::save)
            .map(incidentCategoryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<IncidentCategoryDTO> findOne(Long id) {
        LOG.debug("Request to get IncidentCategory : {}", id);
        return incidentCategoryRepository.findById(id).map(incidentCategoryMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete IncidentCategory : {}", id);
        incidentCategoryRepository.deleteById(id);
    }
}
