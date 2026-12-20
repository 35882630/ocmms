package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.SolarDcArrayRealtimeData;
import com.ocmms.cmms.repository.SolarDcArrayRealtimeDataRepository;
import com.ocmms.cmms.service.SolarDcArrayRealtimeDataService;
import com.ocmms.cmms.service.dto.SolarDcArrayRealtimeDataDTO;
import com.ocmms.cmms.service.mapper.SolarDcArrayRealtimeDataMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.SolarDcArrayRealtimeData}.
 */
@Service
@Transactional
public class SolarDcArrayRealtimeDataServiceImpl implements SolarDcArrayRealtimeDataService {

    private static final Logger LOG = LoggerFactory.getLogger(SolarDcArrayRealtimeDataServiceImpl.class);

    private final SolarDcArrayRealtimeDataRepository solarDcArrayRealtimeDataRepository;

    private final SolarDcArrayRealtimeDataMapper solarDcArrayRealtimeDataMapper;

    public SolarDcArrayRealtimeDataServiceImpl(
        SolarDcArrayRealtimeDataRepository solarDcArrayRealtimeDataRepository,
        SolarDcArrayRealtimeDataMapper solarDcArrayRealtimeDataMapper
    ) {
        this.solarDcArrayRealtimeDataRepository = solarDcArrayRealtimeDataRepository;
        this.solarDcArrayRealtimeDataMapper = solarDcArrayRealtimeDataMapper;
    }

    @Override
    public SolarDcArrayRealtimeDataDTO save(SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO) {
        LOG.debug("Request to save SolarDcArrayRealtimeData : {}", solarDcArrayRealtimeDataDTO);
        SolarDcArrayRealtimeData solarDcArrayRealtimeData = solarDcArrayRealtimeDataMapper.toEntity(solarDcArrayRealtimeDataDTO);
        solarDcArrayRealtimeData = solarDcArrayRealtimeDataRepository.save(solarDcArrayRealtimeData);
        return solarDcArrayRealtimeDataMapper.toDto(solarDcArrayRealtimeData);
    }

    @Override
    public SolarDcArrayRealtimeDataDTO update(SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO) {
        LOG.debug("Request to update SolarDcArrayRealtimeData : {}", solarDcArrayRealtimeDataDTO);
        SolarDcArrayRealtimeData solarDcArrayRealtimeData = solarDcArrayRealtimeDataMapper.toEntity(solarDcArrayRealtimeDataDTO);
        solarDcArrayRealtimeData.setIsPersisted();
        solarDcArrayRealtimeData = solarDcArrayRealtimeDataRepository.save(solarDcArrayRealtimeData);
        return solarDcArrayRealtimeDataMapper.toDto(solarDcArrayRealtimeData);
    }

    @Override
    public Optional<SolarDcArrayRealtimeDataDTO> partialUpdate(SolarDcArrayRealtimeDataDTO solarDcArrayRealtimeDataDTO) {
        LOG.debug("Request to partially update SolarDcArrayRealtimeData : {}", solarDcArrayRealtimeDataDTO);

        return solarDcArrayRealtimeDataRepository
            .findById(solarDcArrayRealtimeDataDTO.getId())
            .map(existingSolarDcArrayRealtimeData -> {
                solarDcArrayRealtimeDataMapper.partialUpdate(existingSolarDcArrayRealtimeData, solarDcArrayRealtimeDataDTO);

                return existingSolarDcArrayRealtimeData;
            })
            .map(solarDcArrayRealtimeDataRepository::save)
            .map(solarDcArrayRealtimeDataMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<SolarDcArrayRealtimeDataDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all SolarDcArrayRealtimeDatas");
        return solarDcArrayRealtimeDataRepository.findAll(pageable).map(solarDcArrayRealtimeDataMapper::toDto);
    }

    public Page<SolarDcArrayRealtimeDataDTO> findAllWithEagerRelationships(Pageable pageable) {
        return solarDcArrayRealtimeDataRepository.findAllWithEagerRelationships(pageable).map(solarDcArrayRealtimeDataMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SolarDcArrayRealtimeDataDTO> findOne(Long id) {
        LOG.debug("Request to get SolarDcArrayRealtimeData : {}", id);
        return solarDcArrayRealtimeDataRepository.findOneWithEagerRelationships(id).map(solarDcArrayRealtimeDataMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete SolarDcArrayRealtimeData : {}", id);
        solarDcArrayRealtimeDataRepository.deleteById(id);
    }
}
