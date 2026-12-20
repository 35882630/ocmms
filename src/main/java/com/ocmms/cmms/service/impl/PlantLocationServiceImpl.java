package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.PlantLocation;
import com.ocmms.cmms.repository.PlantLocationRepository;
import com.ocmms.cmms.service.PlantLocationService;
import com.ocmms.cmms.service.dto.PlantLocationDTO;
import com.ocmms.cmms.service.mapper.PlantLocationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.PlantLocation}.
 */
@Service
@Transactional
public class PlantLocationServiceImpl implements PlantLocationService {

    private static final Logger LOG = LoggerFactory.getLogger(PlantLocationServiceImpl.class);

    private final PlantLocationRepository plantLocationRepository;

    private final PlantLocationMapper plantLocationMapper;

    public PlantLocationServiceImpl(PlantLocationRepository plantLocationRepository, PlantLocationMapper plantLocationMapper) {
        this.plantLocationRepository = plantLocationRepository;
        this.plantLocationMapper = plantLocationMapper;
    }

    @Override
    public PlantLocationDTO save(PlantLocationDTO plantLocationDTO) {
        LOG.debug("Request to save PlantLocation : {}", plantLocationDTO);
        PlantLocation plantLocation = plantLocationMapper.toEntity(plantLocationDTO);
        plantLocation = plantLocationRepository.save(plantLocation);
        return plantLocationMapper.toDto(plantLocation);
    }

    @Override
    public PlantLocationDTO update(PlantLocationDTO plantLocationDTO) {
        LOG.debug("Request to update PlantLocation : {}", plantLocationDTO);
        PlantLocation plantLocation = plantLocationMapper.toEntity(plantLocationDTO);
        plantLocation.setIsPersisted();
        plantLocation = plantLocationRepository.save(plantLocation);
        return plantLocationMapper.toDto(plantLocation);
    }

    @Override
    public Optional<PlantLocationDTO> partialUpdate(PlantLocationDTO plantLocationDTO) {
        LOG.debug("Request to partially update PlantLocation : {}", plantLocationDTO);

        return plantLocationRepository
            .findById(plantLocationDTO.getId())
            .map(existingPlantLocation -> {
                plantLocationMapper.partialUpdate(existingPlantLocation, plantLocationDTO);

                return existingPlantLocation;
            })
            .map(plantLocationRepository::save)
            .map(plantLocationMapper::toDto);
    }

    public Page<PlantLocationDTO> findAllWithEagerRelationships(Pageable pageable) {
        return plantLocationRepository.findAllWithEagerRelationships(pageable).map(plantLocationMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<PlantLocationDTO> findOne(Long id) {
        LOG.debug("Request to get PlantLocation : {}", id);
        return plantLocationRepository.findOneWithEagerRelationships(id).map(plantLocationMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete PlantLocation : {}", id);
        plantLocationRepository.deleteById(id);
    }
}
