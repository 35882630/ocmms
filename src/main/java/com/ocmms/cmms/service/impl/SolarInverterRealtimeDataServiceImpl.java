package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.SolarInverterRealtimeData;
import com.ocmms.cmms.repository.SolarInverterRealtimeDataRepository;
import com.ocmms.cmms.service.SolarInverterRealtimeDataService;
import com.ocmms.cmms.service.dto.SolarInverterRealtimeDataDTO;
import com.ocmms.cmms.service.mapper.SolarInverterRealtimeDataMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.SolarInverterRealtimeData}.
 */
@Service
@Transactional
public class SolarInverterRealtimeDataServiceImpl implements SolarInverterRealtimeDataService {

    private static final Logger LOG = LoggerFactory.getLogger(SolarInverterRealtimeDataServiceImpl.class);

    private final SolarInverterRealtimeDataRepository solarInverterRealtimeDataRepository;

    private final SolarInverterRealtimeDataMapper solarInverterRealtimeDataMapper;

    public SolarInverterRealtimeDataServiceImpl(
        SolarInverterRealtimeDataRepository solarInverterRealtimeDataRepository,
        SolarInverterRealtimeDataMapper solarInverterRealtimeDataMapper
    ) {
        this.solarInverterRealtimeDataRepository = solarInverterRealtimeDataRepository;
        this.solarInverterRealtimeDataMapper = solarInverterRealtimeDataMapper;
    }

    @Override
    public SolarInverterRealtimeDataDTO save(SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO) {
        LOG.debug("Request to save SolarInverterRealtimeData : {}", solarInverterRealtimeDataDTO);
        SolarInverterRealtimeData solarInverterRealtimeData = solarInverterRealtimeDataMapper.toEntity(solarInverterRealtimeDataDTO);
        solarInverterRealtimeData = solarInverterRealtimeDataRepository.save(solarInverterRealtimeData);
        return solarInverterRealtimeDataMapper.toDto(solarInverterRealtimeData);
    }

    @Override
    public SolarInverterRealtimeDataDTO update(SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO) {
        LOG.debug("Request to update SolarInverterRealtimeData : {}", solarInverterRealtimeDataDTO);
        SolarInverterRealtimeData solarInverterRealtimeData = solarInverterRealtimeDataMapper.toEntity(solarInverterRealtimeDataDTO);
        solarInverterRealtimeData.setIsPersisted();
        solarInverterRealtimeData = solarInverterRealtimeDataRepository.save(solarInverterRealtimeData);
        return solarInverterRealtimeDataMapper.toDto(solarInverterRealtimeData);
    }

    @Override
    public Optional<SolarInverterRealtimeDataDTO> partialUpdate(SolarInverterRealtimeDataDTO solarInverterRealtimeDataDTO) {
        LOG.debug("Request to partially update SolarInverterRealtimeData : {}", solarInverterRealtimeDataDTO);

        return solarInverterRealtimeDataRepository
            .findById(solarInverterRealtimeDataDTO.getId())
            .map(existingSolarInverterRealtimeData -> {
                solarInverterRealtimeDataMapper.partialUpdate(existingSolarInverterRealtimeData, solarInverterRealtimeDataDTO);

                return existingSolarInverterRealtimeData;
            })
            .map(solarInverterRealtimeDataRepository::save)
            .map(solarInverterRealtimeDataMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SolarInverterRealtimeDataDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all SolarInverterRealtimeDatas");
        return solarInverterRealtimeDataRepository.findAll(pageable).map(solarInverterRealtimeDataMapper::toDto);
    }

    public Page<SolarInverterRealtimeDataDTO> findAllWithEagerRelationships(Pageable pageable) {
        return solarInverterRealtimeDataRepository.findAllWithEagerRelationships(pageable).map(solarInverterRealtimeDataMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SolarInverterRealtimeDataDTO> findOne(Long id) {
        LOG.debug("Request to get SolarInverterRealtimeData : {}", id);
        return solarInverterRealtimeDataRepository.findOneWithEagerRelationships(id).map(solarInverterRealtimeDataMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete SolarInverterRealtimeData : {}", id);
        solarInverterRealtimeDataRepository.deleteById(id);
    }
}
