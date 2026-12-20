package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.SolarDcArray;
import com.ocmms.cmms.repository.SolarDcArrayRepository;
import com.ocmms.cmms.service.SolarDcArrayService;
import com.ocmms.cmms.service.dto.SolarDcArrayDTO;
import com.ocmms.cmms.service.mapper.SolarDcArrayMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.SolarDcArray}.
 */
@Service
@Transactional
public class SolarDcArrayServiceImpl implements SolarDcArrayService {

    private static final Logger LOG = LoggerFactory.getLogger(SolarDcArrayServiceImpl.class);

    private final SolarDcArrayRepository solarDcArrayRepository;

    private final SolarDcArrayMapper solarDcArrayMapper;

    public SolarDcArrayServiceImpl(SolarDcArrayRepository solarDcArrayRepository, SolarDcArrayMapper solarDcArrayMapper) {
        this.solarDcArrayRepository = solarDcArrayRepository;
        this.solarDcArrayMapper = solarDcArrayMapper;
    }

    @Override
    public SolarDcArrayDTO save(SolarDcArrayDTO solarDcArrayDTO) {
        LOG.debug("Request to save SolarDcArray : {}", solarDcArrayDTO);
        SolarDcArray solarDcArray = solarDcArrayMapper.toEntity(solarDcArrayDTO);
        solarDcArray = solarDcArrayRepository.save(solarDcArray);
        return solarDcArrayMapper.toDto(solarDcArray);
    }

    @Override
    public SolarDcArrayDTO update(SolarDcArrayDTO solarDcArrayDTO) {
        LOG.debug("Request to update SolarDcArray : {}", solarDcArrayDTO);
        SolarDcArray solarDcArray = solarDcArrayMapper.toEntity(solarDcArrayDTO);
        solarDcArray.setIsPersisted();
        solarDcArray = solarDcArrayRepository.save(solarDcArray);
        return solarDcArrayMapper.toDto(solarDcArray);
    }

    @Override
    public Optional<SolarDcArrayDTO> partialUpdate(SolarDcArrayDTO solarDcArrayDTO) {
        LOG.debug("Request to partially update SolarDcArray : {}", solarDcArrayDTO);

        return solarDcArrayRepository
            .findById(solarDcArrayDTO.getId())
            .map(existingSolarDcArray -> {
                solarDcArrayMapper.partialUpdate(existingSolarDcArray, solarDcArrayDTO);

                return existingSolarDcArray;
            })
            .map(solarDcArrayRepository::save)
            .map(solarDcArrayMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SolarDcArrayDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all SolarDcArrays");
        return solarDcArrayRepository.findAll(pageable).map(solarDcArrayMapper::toDto);
    }

    public Page<SolarDcArrayDTO> findAllWithEagerRelationships(Pageable pageable) {
        return solarDcArrayRepository.findAllWithEagerRelationships(pageable).map(solarDcArrayMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SolarDcArrayDTO> findOne(Long id) {
        LOG.debug("Request to get SolarDcArray : {}", id);
        return solarDcArrayRepository.findOneWithEagerRelationships(id).map(solarDcArrayMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete SolarDcArray : {}", id);
        solarDcArrayRepository.deleteById(id);
    }
}
