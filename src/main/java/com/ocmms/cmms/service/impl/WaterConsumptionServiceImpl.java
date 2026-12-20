package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.WaterConsumption;
import com.ocmms.cmms.repository.WaterConsumptionRepository;
import com.ocmms.cmms.service.WaterConsumptionService;
import com.ocmms.cmms.service.dto.WaterConsumptionDTO;
import com.ocmms.cmms.service.mapper.WaterConsumptionMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.WaterConsumption}.
 */
@Service
@Transactional
public class WaterConsumptionServiceImpl implements WaterConsumptionService {

    private static final Logger LOG = LoggerFactory.getLogger(WaterConsumptionServiceImpl.class);

    private final WaterConsumptionRepository waterConsumptionRepository;

    private final WaterConsumptionMapper waterConsumptionMapper;

    public WaterConsumptionServiceImpl(
        WaterConsumptionRepository waterConsumptionRepository,
        WaterConsumptionMapper waterConsumptionMapper
    ) {
        this.waterConsumptionRepository = waterConsumptionRepository;
        this.waterConsumptionMapper = waterConsumptionMapper;
    }

    @Override
    public WaterConsumptionDTO save(WaterConsumptionDTO waterConsumptionDTO) {
        LOG.debug("Request to save WaterConsumption : {}", waterConsumptionDTO);
        WaterConsumption waterConsumption = waterConsumptionMapper.toEntity(waterConsumptionDTO);
        waterConsumption = waterConsumptionRepository.save(waterConsumption);
        return waterConsumptionMapper.toDto(waterConsumption);
    }

    @Override
    public WaterConsumptionDTO update(WaterConsumptionDTO waterConsumptionDTO) {
        LOG.debug("Request to update WaterConsumption : {}", waterConsumptionDTO);
        WaterConsumption waterConsumption = waterConsumptionMapper.toEntity(waterConsumptionDTO);
        waterConsumption.setIsPersisted();
        waterConsumption = waterConsumptionRepository.save(waterConsumption);
        return waterConsumptionMapper.toDto(waterConsumption);
    }

    @Override
    public Optional<WaterConsumptionDTO> partialUpdate(WaterConsumptionDTO waterConsumptionDTO) {
        LOG.debug("Request to partially update WaterConsumption : {}", waterConsumptionDTO);

        return waterConsumptionRepository
            .findById(waterConsumptionDTO.getId())
            .map(existingWaterConsumption -> {
                waterConsumptionMapper.partialUpdate(existingWaterConsumption, waterConsumptionDTO);

                return existingWaterConsumption;
            })
            .map(waterConsumptionRepository::save)
            .map(waterConsumptionMapper::toDto);
    }

    public Page<WaterConsumptionDTO> findAllWithEagerRelationships(Pageable pageable) {
        return waterConsumptionRepository.findAllWithEagerRelationships(pageable).map(waterConsumptionMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<WaterConsumptionDTO> findOne(Long id) {
        LOG.debug("Request to get WaterConsumption : {}", id);
        return waterConsumptionRepository.findOneWithEagerRelationships(id).map(waterConsumptionMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete WaterConsumption : {}", id);
        waterConsumptionRepository.deleteById(id);
    }
}
