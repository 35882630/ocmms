package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.OtTagConfiguration;
import com.ocmms.cmms.repository.OtTagConfigurationRepository;
import com.ocmms.cmms.service.OtTagConfigurationService;
import com.ocmms.cmms.service.dto.OtTagConfigurationDTO;
import com.ocmms.cmms.service.mapper.OtTagConfigurationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.OtTagConfiguration}.
 */
@Service
@Transactional
public class OtTagConfigurationServiceImpl implements OtTagConfigurationService {

    private static final Logger LOG = LoggerFactory.getLogger(OtTagConfigurationServiceImpl.class);

    private final OtTagConfigurationRepository otTagConfigurationRepository;

    private final OtTagConfigurationMapper otTagConfigurationMapper;

    public OtTagConfigurationServiceImpl(
        OtTagConfigurationRepository otTagConfigurationRepository,
        OtTagConfigurationMapper otTagConfigurationMapper
    ) {
        this.otTagConfigurationRepository = otTagConfigurationRepository;
        this.otTagConfigurationMapper = otTagConfigurationMapper;
    }

    @Override
    public OtTagConfigurationDTO save(OtTagConfigurationDTO otTagConfigurationDTO) {
        LOG.debug("Request to save OtTagConfiguration : {}", otTagConfigurationDTO);
        OtTagConfiguration otTagConfiguration = otTagConfigurationMapper.toEntity(otTagConfigurationDTO);
        otTagConfiguration = otTagConfigurationRepository.save(otTagConfiguration);
        return otTagConfigurationMapper.toDto(otTagConfiguration);
    }

    @Override
    public OtTagConfigurationDTO update(OtTagConfigurationDTO otTagConfigurationDTO) {
        LOG.debug("Request to update OtTagConfiguration : {}", otTagConfigurationDTO);
        OtTagConfiguration otTagConfiguration = otTagConfigurationMapper.toEntity(otTagConfigurationDTO);
        otTagConfiguration.setIsPersisted();
        otTagConfiguration = otTagConfigurationRepository.save(otTagConfiguration);
        return otTagConfigurationMapper.toDto(otTagConfiguration);
    }

    @Override
    public Optional<OtTagConfigurationDTO> partialUpdate(OtTagConfigurationDTO otTagConfigurationDTO) {
        LOG.debug("Request to partially update OtTagConfiguration : {}", otTagConfigurationDTO);

        return otTagConfigurationRepository
            .findById(otTagConfigurationDTO.getId())
            .map(existingOtTagConfiguration -> {
                otTagConfigurationMapper.partialUpdate(existingOtTagConfiguration, otTagConfigurationDTO);

                return existingOtTagConfiguration;
            })
            .map(otTagConfigurationRepository::save)
            .map(otTagConfigurationMapper::toDto);
    }

    public Page<OtTagConfigurationDTO> findAllWithEagerRelationships(Pageable pageable) {
        return otTagConfigurationRepository.findAllWithEagerRelationships(pageable).map(otTagConfigurationMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OtTagConfigurationDTO> findOne(Long id) {
        LOG.debug("Request to get OtTagConfiguration : {}", id);
        return otTagConfigurationRepository.findOneWithEagerRelationships(id).map(otTagConfigurationMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete OtTagConfiguration : {}", id);
        otTagConfigurationRepository.deleteById(id);
    }
}
