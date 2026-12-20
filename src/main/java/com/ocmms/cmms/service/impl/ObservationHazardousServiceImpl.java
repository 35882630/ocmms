package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ObservationHazardous;
import com.ocmms.cmms.repository.ObservationHazardousRepository;
import com.ocmms.cmms.service.ObservationHazardousService;
import com.ocmms.cmms.service.dto.ObservationHazardousDTO;
import com.ocmms.cmms.service.mapper.ObservationHazardousMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ObservationHazardous}.
 */
@Service
@Transactional
public class ObservationHazardousServiceImpl implements ObservationHazardousService {

    private static final Logger LOG = LoggerFactory.getLogger(ObservationHazardousServiceImpl.class);

    private final ObservationHazardousRepository observationHazardousRepository;

    private final ObservationHazardousMapper observationHazardousMapper;

    public ObservationHazardousServiceImpl(
        ObservationHazardousRepository observationHazardousRepository,
        ObservationHazardousMapper observationHazardousMapper
    ) {
        this.observationHazardousRepository = observationHazardousRepository;
        this.observationHazardousMapper = observationHazardousMapper;
    }

    @Override
    public ObservationHazardousDTO save(ObservationHazardousDTO observationHazardousDTO) {
        LOG.debug("Request to save ObservationHazardous : {}", observationHazardousDTO);
        ObservationHazardous observationHazardous = observationHazardousMapper.toEntity(observationHazardousDTO);
        observationHazardous = observationHazardousRepository.save(observationHazardous);
        return observationHazardousMapper.toDto(observationHazardous);
    }

    @Override
    public ObservationHazardousDTO update(ObservationHazardousDTO observationHazardousDTO) {
        LOG.debug("Request to update ObservationHazardous : {}", observationHazardousDTO);
        ObservationHazardous observationHazardous = observationHazardousMapper.toEntity(observationHazardousDTO);
        observationHazardous.setIsPersisted();
        observationHazardous = observationHazardousRepository.save(observationHazardous);
        return observationHazardousMapper.toDto(observationHazardous);
    }

    @Override
    public Optional<ObservationHazardousDTO> partialUpdate(ObservationHazardousDTO observationHazardousDTO) {
        LOG.debug("Request to partially update ObservationHazardous : {}", observationHazardousDTO);

        return observationHazardousRepository
            .findById(observationHazardousDTO.getId())
            .map(existingObservationHazardous -> {
                observationHazardousMapper.partialUpdate(existingObservationHazardous, observationHazardousDTO);

                return existingObservationHazardous;
            })
            .map(observationHazardousRepository::save)
            .map(observationHazardousMapper::toDto);
    }

    public Page<ObservationHazardousDTO> findAllWithEagerRelationships(Pageable pageable) {
        return observationHazardousRepository.findAllWithEagerRelationships(pageable).map(observationHazardousMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ObservationHazardousDTO> findOne(Long id) {
        LOG.debug("Request to get ObservationHazardous : {}", id);
        return observationHazardousRepository.findOneWithEagerRelationships(id).map(observationHazardousMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ObservationHazardous : {}", id);
        observationHazardousRepository.deleteById(id);
    }
}
