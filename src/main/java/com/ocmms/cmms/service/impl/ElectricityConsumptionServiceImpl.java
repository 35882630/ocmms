package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ElectricityConsumption;
import com.ocmms.cmms.repository.ElectricityConsumptionRepository;
import com.ocmms.cmms.service.ElectricityConsumptionService;
import com.ocmms.cmms.service.dto.ElectricityConsumptionDTO;
import com.ocmms.cmms.service.mapper.ElectricityConsumptionMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ElectricityConsumption}.
 */
@Service
@Transactional
public class ElectricityConsumptionServiceImpl implements ElectricityConsumptionService {

    private static final Logger LOG = LoggerFactory.getLogger(ElectricityConsumptionServiceImpl.class);

    private final ElectricityConsumptionRepository electricityConsumptionRepository;

    private final ElectricityConsumptionMapper electricityConsumptionMapper;

    public ElectricityConsumptionServiceImpl(
        ElectricityConsumptionRepository electricityConsumptionRepository,
        ElectricityConsumptionMapper electricityConsumptionMapper
    ) {
        this.electricityConsumptionRepository = electricityConsumptionRepository;
        this.electricityConsumptionMapper = electricityConsumptionMapper;
    }

    @Override
    public ElectricityConsumptionDTO save(ElectricityConsumptionDTO electricityConsumptionDTO) {
        LOG.debug("Request to save ElectricityConsumption : {}", electricityConsumptionDTO);
        ElectricityConsumption electricityConsumption = electricityConsumptionMapper.toEntity(electricityConsumptionDTO);
        electricityConsumption = electricityConsumptionRepository.save(electricityConsumption);
        return electricityConsumptionMapper.toDto(electricityConsumption);
    }

    @Override
    public ElectricityConsumptionDTO update(ElectricityConsumptionDTO electricityConsumptionDTO) {
        LOG.debug("Request to update ElectricityConsumption : {}", electricityConsumptionDTO);
        ElectricityConsumption electricityConsumption = electricityConsumptionMapper.toEntity(electricityConsumptionDTO);
        electricityConsumption.setIsPersisted();
        electricityConsumption = electricityConsumptionRepository.save(electricityConsumption);
        return electricityConsumptionMapper.toDto(electricityConsumption);
    }

    @Override
    public Optional<ElectricityConsumptionDTO> partialUpdate(ElectricityConsumptionDTO electricityConsumptionDTO) {
        LOG.debug("Request to partially update ElectricityConsumption : {}", electricityConsumptionDTO);

        return electricityConsumptionRepository
            .findById(electricityConsumptionDTO.getId())
            .map(existingElectricityConsumption -> {
                electricityConsumptionMapper.partialUpdate(existingElectricityConsumption, electricityConsumptionDTO);

                return existingElectricityConsumption;
            })
            .map(electricityConsumptionRepository::save)
            .map(electricityConsumptionMapper::toDto);
    }

    public Page<ElectricityConsumptionDTO> findAllWithEagerRelationships(Pageable pageable) {
        return electricityConsumptionRepository.findAllWithEagerRelationships(pageable).map(electricityConsumptionMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ElectricityConsumptionDTO> findOne(Long id) {
        LOG.debug("Request to get ElectricityConsumption : {}", id);
        return electricityConsumptionRepository.findOneWithEagerRelationships(id).map(electricityConsumptionMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ElectricityConsumption : {}", id);
        electricityConsumptionRepository.deleteById(id);
    }
}
