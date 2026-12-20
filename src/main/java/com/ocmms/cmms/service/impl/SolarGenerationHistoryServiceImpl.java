package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.SolarGenerationHistory;
import com.ocmms.cmms.repository.SolarGenerationHistoryRepository;
import com.ocmms.cmms.service.SolarGenerationHistoryService;
import com.ocmms.cmms.service.dto.SolarGenerationHistoryDTO;
import com.ocmms.cmms.service.mapper.SolarGenerationHistoryMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.SolarGenerationHistory}.
 */
@Service
@Transactional
public class SolarGenerationHistoryServiceImpl implements SolarGenerationHistoryService {

    private static final Logger LOG = LoggerFactory.getLogger(SolarGenerationHistoryServiceImpl.class);

    private final SolarGenerationHistoryRepository solarGenerationHistoryRepository;

    private final SolarGenerationHistoryMapper solarGenerationHistoryMapper;

    public SolarGenerationHistoryServiceImpl(
        SolarGenerationHistoryRepository solarGenerationHistoryRepository,
        SolarGenerationHistoryMapper solarGenerationHistoryMapper
    ) {
        this.solarGenerationHistoryRepository = solarGenerationHistoryRepository;
        this.solarGenerationHistoryMapper = solarGenerationHistoryMapper;
    }

    @Override
    public SolarGenerationHistoryDTO save(SolarGenerationHistoryDTO solarGenerationHistoryDTO) {
        LOG.debug("Request to save SolarGenerationHistory : {}", solarGenerationHistoryDTO);
        SolarGenerationHistory solarGenerationHistory = solarGenerationHistoryMapper.toEntity(solarGenerationHistoryDTO);
        solarGenerationHistory = solarGenerationHistoryRepository.save(solarGenerationHistory);
        return solarGenerationHistoryMapper.toDto(solarGenerationHistory);
    }

    @Override
    public SolarGenerationHistoryDTO update(SolarGenerationHistoryDTO solarGenerationHistoryDTO) {
        LOG.debug("Request to update SolarGenerationHistory : {}", solarGenerationHistoryDTO);
        SolarGenerationHistory solarGenerationHistory = solarGenerationHistoryMapper.toEntity(solarGenerationHistoryDTO);
        solarGenerationHistory.setIsPersisted();
        solarGenerationHistory = solarGenerationHistoryRepository.save(solarGenerationHistory);
        return solarGenerationHistoryMapper.toDto(solarGenerationHistory);
    }

    @Override
    public Optional<SolarGenerationHistoryDTO> partialUpdate(SolarGenerationHistoryDTO solarGenerationHistoryDTO) {
        LOG.debug("Request to partially update SolarGenerationHistory : {}", solarGenerationHistoryDTO);

        return solarGenerationHistoryRepository
            .findById(solarGenerationHistoryDTO.getId())
            .map(existingSolarGenerationHistory -> {
                solarGenerationHistoryMapper.partialUpdate(existingSolarGenerationHistory, solarGenerationHistoryDTO);

                return existingSolarGenerationHistory;
            })
            .map(solarGenerationHistoryRepository::save)
            .map(solarGenerationHistoryMapper::toDto);
    }

    public Page<SolarGenerationHistoryDTO> findAllWithEagerRelationships(Pageable pageable) {
        return solarGenerationHistoryRepository.findAllWithEagerRelationships(pageable).map(solarGenerationHistoryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<SolarGenerationHistoryDTO> findOne(Long id) {
        LOG.debug("Request to get SolarGenerationHistory : {}", id);
        return solarGenerationHistoryRepository.findOneWithEagerRelationships(id).map(solarGenerationHistoryMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete SolarGenerationHistory : {}", id);
        solarGenerationHistoryRepository.deleteById(id);
    }
}
