package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.UnitOfMeasure;
import com.ocmms.cmms.repository.UnitOfMeasureRepository;
import com.ocmms.cmms.service.UnitOfMeasureService;
import com.ocmms.cmms.service.dto.UnitOfMeasureDTO;
import com.ocmms.cmms.service.mapper.UnitOfMeasureMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.UnitOfMeasure}.
 */
@Service
@Transactional
public class UnitOfMeasureServiceImpl implements UnitOfMeasureService {

    private static final Logger LOG = LoggerFactory.getLogger(UnitOfMeasureServiceImpl.class);

    private final UnitOfMeasureRepository unitOfMeasureRepository;

    private final UnitOfMeasureMapper unitOfMeasureMapper;

    public UnitOfMeasureServiceImpl(UnitOfMeasureRepository unitOfMeasureRepository, UnitOfMeasureMapper unitOfMeasureMapper) {
        this.unitOfMeasureRepository = unitOfMeasureRepository;
        this.unitOfMeasureMapper = unitOfMeasureMapper;
    }

    @Override
    public UnitOfMeasureDTO save(UnitOfMeasureDTO unitOfMeasureDTO) {
        LOG.debug("Request to save UnitOfMeasure : {}", unitOfMeasureDTO);
        UnitOfMeasure unitOfMeasure = unitOfMeasureMapper.toEntity(unitOfMeasureDTO);
        unitOfMeasure = unitOfMeasureRepository.save(unitOfMeasure);
        return unitOfMeasureMapper.toDto(unitOfMeasure);
    }

    @Override
    public UnitOfMeasureDTO update(UnitOfMeasureDTO unitOfMeasureDTO) {
        LOG.debug("Request to update UnitOfMeasure : {}", unitOfMeasureDTO);
        UnitOfMeasure unitOfMeasure = unitOfMeasureMapper.toEntity(unitOfMeasureDTO);
        unitOfMeasure.setIsPersisted();
        unitOfMeasure = unitOfMeasureRepository.save(unitOfMeasure);
        return unitOfMeasureMapper.toDto(unitOfMeasure);
    }

    @Override
    public Optional<UnitOfMeasureDTO> partialUpdate(UnitOfMeasureDTO unitOfMeasureDTO) {
        LOG.debug("Request to partially update UnitOfMeasure : {}", unitOfMeasureDTO);

        return unitOfMeasureRepository
            .findById(unitOfMeasureDTO.getId())
            .map(existingUnitOfMeasure -> {
                unitOfMeasureMapper.partialUpdate(existingUnitOfMeasure, unitOfMeasureDTO);

                return existingUnitOfMeasure;
            })
            .map(unitOfMeasureRepository::save)
            .map(unitOfMeasureMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UnitOfMeasureDTO> findOne(Long id) {
        LOG.debug("Request to get UnitOfMeasure : {}", id);
        return unitOfMeasureRepository.findById(id).map(unitOfMeasureMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete UnitOfMeasure : {}", id);
        unitOfMeasureRepository.deleteById(id);
    }
}
