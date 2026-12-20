package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.WaterIntensity;
import com.ocmms.cmms.repository.WaterIntensityRepository;
import com.ocmms.cmms.service.WaterIntensityService;
import com.ocmms.cmms.service.dto.WaterIntensityDTO;
import com.ocmms.cmms.service.mapper.WaterIntensityMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.WaterIntensity}.
 */
@Service
@Transactional
public class WaterIntensityServiceImpl implements WaterIntensityService {

    private static final Logger LOG = LoggerFactory.getLogger(WaterIntensityServiceImpl.class);

    private final WaterIntensityRepository waterIntensityRepository;

    private final WaterIntensityMapper waterIntensityMapper;

    public WaterIntensityServiceImpl(WaterIntensityRepository waterIntensityRepository, WaterIntensityMapper waterIntensityMapper) {
        this.waterIntensityRepository = waterIntensityRepository;
        this.waterIntensityMapper = waterIntensityMapper;
    }

    @Override
    public WaterIntensityDTO save(WaterIntensityDTO waterIntensityDTO) {
        LOG.debug("Request to save WaterIntensity : {}", waterIntensityDTO);
        WaterIntensity waterIntensity = waterIntensityMapper.toEntity(waterIntensityDTO);
        waterIntensity = waterIntensityRepository.save(waterIntensity);
        return waterIntensityMapper.toDto(waterIntensity);
    }

    @Override
    public WaterIntensityDTO update(WaterIntensityDTO waterIntensityDTO) {
        LOG.debug("Request to update WaterIntensity : {}", waterIntensityDTO);
        WaterIntensity waterIntensity = waterIntensityMapper.toEntity(waterIntensityDTO);
        waterIntensity.setIsPersisted();
        waterIntensity = waterIntensityRepository.save(waterIntensity);
        return waterIntensityMapper.toDto(waterIntensity);
    }

    @Override
    public Optional<WaterIntensityDTO> partialUpdate(WaterIntensityDTO waterIntensityDTO) {
        LOG.debug("Request to partially update WaterIntensity : {}", waterIntensityDTO);

        return waterIntensityRepository
            .findById(waterIntensityDTO.getId())
            .map(existingWaterIntensity -> {
                waterIntensityMapper.partialUpdate(existingWaterIntensity, waterIntensityDTO);

                return existingWaterIntensity;
            })
            .map(waterIntensityRepository::save)
            .map(waterIntensityMapper::toDto);
    }

    public Page<WaterIntensityDTO> findAllWithEagerRelationships(Pageable pageable) {
        return waterIntensityRepository.findAllWithEagerRelationships(pageable).map(waterIntensityMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WaterIntensityDTO> findOne(Long id) {
        LOG.debug("Request to get WaterIntensity : {}", id);
        return waterIntensityRepository.findOneWithEagerRelationships(id).map(waterIntensityMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete WaterIntensity : {}", id);
        waterIntensityRepository.deleteById(id);
    }
}
