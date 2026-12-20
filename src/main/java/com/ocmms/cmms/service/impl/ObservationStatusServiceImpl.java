package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ObservationStatus;
import com.ocmms.cmms.repository.ObservationStatusRepository;
import com.ocmms.cmms.service.ObservationStatusService;
import com.ocmms.cmms.service.dto.ObservationStatusDTO;
import com.ocmms.cmms.service.mapper.ObservationStatusMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ObservationStatus}.
 */
@Service
@Transactional
public class ObservationStatusServiceImpl implements ObservationStatusService {

    private static final Logger LOG = LoggerFactory.getLogger(ObservationStatusServiceImpl.class);

    private final ObservationStatusRepository observationStatusRepository;

    private final ObservationStatusMapper observationStatusMapper;

    public ObservationStatusServiceImpl(
        ObservationStatusRepository observationStatusRepository,
        ObservationStatusMapper observationStatusMapper
    ) {
        this.observationStatusRepository = observationStatusRepository;
        this.observationStatusMapper = observationStatusMapper;
    }

    @Override
    public ObservationStatusDTO save(ObservationStatusDTO observationStatusDTO) {
        LOG.debug("Request to save ObservationStatus : {}", observationStatusDTO);
        ObservationStatus observationStatus = observationStatusMapper.toEntity(observationStatusDTO);
        observationStatus = observationStatusRepository.save(observationStatus);
        return observationStatusMapper.toDto(observationStatus);
    }

    @Override
    public ObservationStatusDTO update(ObservationStatusDTO observationStatusDTO) {
        LOG.debug("Request to update ObservationStatus : {}", observationStatusDTO);
        ObservationStatus observationStatus = observationStatusMapper.toEntity(observationStatusDTO);
        observationStatus.setIsPersisted();
        observationStatus = observationStatusRepository.save(observationStatus);
        return observationStatusMapper.toDto(observationStatus);
    }

    @Override
    public Optional<ObservationStatusDTO> partialUpdate(ObservationStatusDTO observationStatusDTO) {
        LOG.debug("Request to partially update ObservationStatus : {}", observationStatusDTO);

        return observationStatusRepository
            .findById(observationStatusDTO.getId())
            .map(existingObservationStatus -> {
                observationStatusMapper.partialUpdate(existingObservationStatus, observationStatusDTO);

                return existingObservationStatus;
            })
            .map(observationStatusRepository::save)
            .map(observationStatusMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ObservationStatusDTO> findOne(Long id) {
        LOG.debug("Request to get ObservationStatus : {}", id);
        return observationStatusRepository.findById(id).map(observationStatusMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ObservationStatus : {}", id);
        observationStatusRepository.deleteById(id);
    }
}
