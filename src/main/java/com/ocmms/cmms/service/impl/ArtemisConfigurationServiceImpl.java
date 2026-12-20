package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.ArtemisConfiguration;
import com.ocmms.cmms.repository.ArtemisConfigurationRepository;
import com.ocmms.cmms.service.ArtemisConfigurationService;
import com.ocmms.cmms.service.dto.ArtemisConfigurationDTO;
import com.ocmms.cmms.service.mapper.ArtemisConfigurationMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.ArtemisConfiguration}.
 */
@Service
@Transactional
public class ArtemisConfigurationServiceImpl implements ArtemisConfigurationService {

    private static final Logger LOG = LoggerFactory.getLogger(ArtemisConfigurationServiceImpl.class);

    private final ArtemisConfigurationRepository artemisConfigurationRepository;

    private final ArtemisConfigurationMapper artemisConfigurationMapper;

    public ArtemisConfigurationServiceImpl(
        ArtemisConfigurationRepository artemisConfigurationRepository,
        ArtemisConfigurationMapper artemisConfigurationMapper
    ) {
        this.artemisConfigurationRepository = artemisConfigurationRepository;
        this.artemisConfigurationMapper = artemisConfigurationMapper;
    }

    @Override
    public ArtemisConfigurationDTO save(ArtemisConfigurationDTO artemisConfigurationDTO) {
        LOG.debug("Request to save ArtemisConfiguration : {}", artemisConfigurationDTO);
        ArtemisConfiguration artemisConfiguration = artemisConfigurationMapper.toEntity(artemisConfigurationDTO);
        artemisConfiguration = artemisConfigurationRepository.save(artemisConfiguration);
        return artemisConfigurationMapper.toDto(artemisConfiguration);
    }

    @Override
    public ArtemisConfigurationDTO update(ArtemisConfigurationDTO artemisConfigurationDTO) {
        LOG.debug("Request to update ArtemisConfiguration : {}", artemisConfigurationDTO);
        ArtemisConfiguration artemisConfiguration = artemisConfigurationMapper.toEntity(artemisConfigurationDTO);
        artemisConfiguration.setIsPersisted();
        artemisConfiguration = artemisConfigurationRepository.save(artemisConfiguration);
        return artemisConfigurationMapper.toDto(artemisConfiguration);
    }

    @Override
    public Optional<ArtemisConfigurationDTO> partialUpdate(ArtemisConfigurationDTO artemisConfigurationDTO) {
        LOG.debug("Request to partially update ArtemisConfiguration : {}", artemisConfigurationDTO);

        return artemisConfigurationRepository
            .findById(artemisConfigurationDTO.getId())
            .map(existingArtemisConfiguration -> {
                artemisConfigurationMapper.partialUpdate(existingArtemisConfiguration, artemisConfigurationDTO);

                return existingArtemisConfiguration;
            })
            .map(artemisConfigurationRepository::save)
            .map(artemisConfigurationMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<ArtemisConfigurationDTO> findOne(Long id) {
        LOG.debug("Request to get ArtemisConfiguration : {}", id);
        return artemisConfigurationRepository.findById(id).map(artemisConfigurationMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete ArtemisConfiguration : {}", id);
        artemisConfigurationRepository.deleteById(id);
    }
}
