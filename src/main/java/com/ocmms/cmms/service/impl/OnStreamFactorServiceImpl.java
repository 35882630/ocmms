package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.OnStreamFactor;
import com.ocmms.cmms.repository.OnStreamFactorRepository;
import com.ocmms.cmms.service.OnStreamFactorService;
import com.ocmms.cmms.service.dto.OnStreamFactorDTO;
import com.ocmms.cmms.service.mapper.OnStreamFactorMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.OnStreamFactor}.
 */
@Service
@Transactional
public class OnStreamFactorServiceImpl implements OnStreamFactorService {

    private static final Logger LOG = LoggerFactory.getLogger(OnStreamFactorServiceImpl.class);

    private final OnStreamFactorRepository onStreamFactorRepository;

    private final OnStreamFactorMapper onStreamFactorMapper;

    public OnStreamFactorServiceImpl(OnStreamFactorRepository onStreamFactorRepository, OnStreamFactorMapper onStreamFactorMapper) {
        this.onStreamFactorRepository = onStreamFactorRepository;
        this.onStreamFactorMapper = onStreamFactorMapper;
    }

    @Override
    public OnStreamFactorDTO save(OnStreamFactorDTO onStreamFactorDTO) {
        LOG.debug("Request to save OnStreamFactor : {}", onStreamFactorDTO);
        OnStreamFactor onStreamFactor = onStreamFactorMapper.toEntity(onStreamFactorDTO);
        onStreamFactor = onStreamFactorRepository.save(onStreamFactor);
        return onStreamFactorMapper.toDto(onStreamFactor);
    }

    @Override
    public OnStreamFactorDTO update(OnStreamFactorDTO onStreamFactorDTO) {
        LOG.debug("Request to update OnStreamFactor : {}", onStreamFactorDTO);
        OnStreamFactor onStreamFactor = onStreamFactorMapper.toEntity(onStreamFactorDTO);
        onStreamFactor.setIsPersisted();
        onStreamFactor = onStreamFactorRepository.save(onStreamFactor);
        return onStreamFactorMapper.toDto(onStreamFactor);
    }

    @Override
    public Optional<OnStreamFactorDTO> partialUpdate(OnStreamFactorDTO onStreamFactorDTO) {
        LOG.debug("Request to partially update OnStreamFactor : {}", onStreamFactorDTO);

        return onStreamFactorRepository
            .findById(onStreamFactorDTO.getId())
            .map(existingOnStreamFactor -> {
                onStreamFactorMapper.partialUpdate(existingOnStreamFactor, onStreamFactorDTO);

                return existingOnStreamFactor;
            })
            .map(onStreamFactorRepository::save)
            .map(onStreamFactorMapper::toDto);
    }

    public Page<OnStreamFactorDTO> findAllWithEagerRelationships(Pageable pageable) {
        return onStreamFactorRepository.findAllWithEagerRelationships(pageable).map(onStreamFactorMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OnStreamFactorDTO> findOne(Long id) {
        LOG.debug("Request to get OnStreamFactor : {}", id);
        return onStreamFactorRepository.findOneWithEagerRelationships(id).map(onStreamFactorMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete OnStreamFactor : {}", id);
        onStreamFactorRepository.deleteById(id);
    }
}
