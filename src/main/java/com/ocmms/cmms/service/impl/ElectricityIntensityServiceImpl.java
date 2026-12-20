package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ElectricityIntensity;
import com.ocmms.cmms.repository.ElectricityIntensityRepository;
import com.ocmms.cmms.service.ElectricityIntensityService;
import com.ocmms.cmms.service.dto.ElectricityIntensityDTO;
import com.ocmms.cmms.service.mapper.ElectricityIntensityMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ElectricityIntensity}.
 */
@Service
@Transactional
public class ElectricityIntensityServiceImpl implements ElectricityIntensityService {

    private static final Logger LOG = LoggerFactory.getLogger(ElectricityIntensityServiceImpl.class);

    private final ElectricityIntensityRepository electricityIntensityRepository;

    private final ElectricityIntensityMapper electricityIntensityMapper;

    public ElectricityIntensityServiceImpl(
        ElectricityIntensityRepository electricityIntensityRepository,
        ElectricityIntensityMapper electricityIntensityMapper
    ) {
        this.electricityIntensityRepository = electricityIntensityRepository;
        this.electricityIntensityMapper = electricityIntensityMapper;
    }

    @Override
    public ElectricityIntensityDTO save(ElectricityIntensityDTO electricityIntensityDTO) {
        LOG.debug("Request to save ElectricityIntensity : {}", electricityIntensityDTO);
        ElectricityIntensity electricityIntensity = electricityIntensityMapper.toEntity(electricityIntensityDTO);
        electricityIntensity = electricityIntensityRepository.save(electricityIntensity);
        return electricityIntensityMapper.toDto(electricityIntensity);
    }

    @Override
    public ElectricityIntensityDTO update(ElectricityIntensityDTO electricityIntensityDTO) {
        LOG.debug("Request to update ElectricityIntensity : {}", electricityIntensityDTO);
        ElectricityIntensity electricityIntensity = electricityIntensityMapper.toEntity(electricityIntensityDTO);
        electricityIntensity.setIsPersisted();
        electricityIntensity = electricityIntensityRepository.save(electricityIntensity);
        return electricityIntensityMapper.toDto(electricityIntensity);
    }

    @Override
    public Optional<ElectricityIntensityDTO> partialUpdate(ElectricityIntensityDTO electricityIntensityDTO) {
        LOG.debug("Request to partially update ElectricityIntensity : {}", electricityIntensityDTO);

        return electricityIntensityRepository
            .findById(electricityIntensityDTO.getId())
            .map(existingElectricityIntensity -> {
                electricityIntensityMapper.partialUpdate(existingElectricityIntensity, electricityIntensityDTO);

                return existingElectricityIntensity;
            })
            .map(electricityIntensityRepository::save)
            .map(electricityIntensityMapper::toDto);
    }

    public Page<ElectricityIntensityDTO> findAllWithEagerRelationships(Pageable pageable) {
        return electricityIntensityRepository.findAllWithEagerRelationships(pageable).map(electricityIntensityMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ElectricityIntensityDTO> findOne(Long id) {
        LOG.debug("Request to get ElectricityIntensity : {}", id);
        return electricityIntensityRepository.findOneWithEagerRelationships(id).map(electricityIntensityMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ElectricityIntensity : {}", id);
        electricityIntensityRepository.deleteById(id);
    }
}
