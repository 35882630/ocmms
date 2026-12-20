package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.PlantSection;
import com.ocmms.cmms.repository.PlantSectionRepository;
import com.ocmms.cmms.service.PlantSectionService;
import com.ocmms.cmms.service.dto.PlantSectionDTO;
import com.ocmms.cmms.service.mapper.PlantSectionMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.PlantSection}.
 */
@Service
@Transactional
public class PlantSectionServiceImpl implements PlantSectionService {

    private static final Logger LOG = LoggerFactory.getLogger(PlantSectionServiceImpl.class);

    private final PlantSectionRepository plantSectionRepository;

    private final PlantSectionMapper plantSectionMapper;

    public PlantSectionServiceImpl(PlantSectionRepository plantSectionRepository, PlantSectionMapper plantSectionMapper) {
        this.plantSectionRepository = plantSectionRepository;
        this.plantSectionMapper = plantSectionMapper;
    }

    @Override
    public PlantSectionDTO save(PlantSectionDTO plantSectionDTO) {
        LOG.debug("Request to save PlantSection : {}", plantSectionDTO);
        PlantSection plantSection = plantSectionMapper.toEntity(plantSectionDTO);
        plantSection = plantSectionRepository.save(plantSection);
        return plantSectionMapper.toDto(plantSection);
    }

    @Override
    public PlantSectionDTO update(PlantSectionDTO plantSectionDTO) {
        LOG.debug("Request to update PlantSection : {}", plantSectionDTO);
        PlantSection plantSection = plantSectionMapper.toEntity(plantSectionDTO);
        plantSection.setIsPersisted();
        plantSection = plantSectionRepository.save(plantSection);
        return plantSectionMapper.toDto(plantSection);
    }

    @Override
    public Optional<PlantSectionDTO> partialUpdate(PlantSectionDTO plantSectionDTO) {
        LOG.debug("Request to partially update PlantSection : {}", plantSectionDTO);

        return plantSectionRepository
            .findById(plantSectionDTO.getId())
            .map(existingPlantSection -> {
                plantSectionMapper.partialUpdate(existingPlantSection, plantSectionDTO);

                return existingPlantSection;
            })
            .map(plantSectionRepository::save)
            .map(plantSectionMapper::toDto);
    }

    public Page<PlantSectionDTO> findAllWithEagerRelationships(Pageable pageable) {
        return plantSectionRepository.findAllWithEagerRelationships(pageable).map(plantSectionMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PlantSectionDTO> findOne(Long id) {
        LOG.debug("Request to get PlantSection : {}", id);
        return plantSectionRepository.findOneWithEagerRelationships(id).map(plantSectionMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete PlantSection : {}", id);
        plantSectionRepository.deleteById(id);
    }
}
