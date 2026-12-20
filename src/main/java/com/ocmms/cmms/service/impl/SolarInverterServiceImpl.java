package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.SolarInverter;
import com.ocmms.cmms.repository.SolarInverterRepository;
import com.ocmms.cmms.service.SolarInverterService;
import com.ocmms.cmms.service.dto.SolarInverterDTO;
import com.ocmms.cmms.service.mapper.SolarInverterMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.SolarInverter}.
 */
@Service
@Transactional
public class SolarInverterServiceImpl implements SolarInverterService {

    private static final Logger LOG = LoggerFactory.getLogger(SolarInverterServiceImpl.class);

    private final SolarInverterRepository solarInverterRepository;

    private final SolarInverterMapper solarInverterMapper;

    public SolarInverterServiceImpl(SolarInverterRepository solarInverterRepository, SolarInverterMapper solarInverterMapper) {
        this.solarInverterRepository = solarInverterRepository;
        this.solarInverterMapper = solarInverterMapper;
    }

    @Override
    public SolarInverterDTO save(SolarInverterDTO solarInverterDTO) {
        LOG.debug("Request to save SolarInverter : {}", solarInverterDTO);
        SolarInverter solarInverter = solarInverterMapper.toEntity(solarInverterDTO);
        solarInverter = solarInverterRepository.save(solarInverter);
        return solarInverterMapper.toDto(solarInverter);
    }

    @Override
    public SolarInverterDTO update(SolarInverterDTO solarInverterDTO) {
        LOG.debug("Request to update SolarInverter : {}", solarInverterDTO);
        SolarInverter solarInverter = solarInverterMapper.toEntity(solarInverterDTO);
        solarInverter.setIsPersisted();
        solarInverter = solarInverterRepository.save(solarInverter);
        return solarInverterMapper.toDto(solarInverter);
    }

    @Override
    public Optional<SolarInverterDTO> partialUpdate(SolarInverterDTO solarInverterDTO) {
        LOG.debug("Request to partially update SolarInverter : {}", solarInverterDTO);

        return solarInverterRepository
            .findById(solarInverterDTO.getId())
            .map(existingSolarInverter -> {
                solarInverterMapper.partialUpdate(existingSolarInverter, solarInverterDTO);

                return existingSolarInverter;
            })
            .map(solarInverterRepository::save)
            .map(solarInverterMapper::toDto);
    }

    public Page<SolarInverterDTO> findAllWithEagerRelationships(Pageable pageable) {
        return solarInverterRepository.findAllWithEagerRelationships(pageable).map(solarInverterMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SolarInverterDTO> findOne(Long id) {
        LOG.debug("Request to get SolarInverter : {}", id);
        return solarInverterRepository.findOneWithEagerRelationships(id).map(solarInverterMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete SolarInverter : {}", id);
        solarInverterRepository.deleteById(id);
    }
}
