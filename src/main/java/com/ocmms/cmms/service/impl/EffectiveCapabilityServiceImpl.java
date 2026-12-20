package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.EffectiveCapability;
import com.ocmms.cmms.repository.EffectiveCapabilityRepository;
import com.ocmms.cmms.service.EffectiveCapabilityService;
import com.ocmms.cmms.service.dto.EffectiveCapabilityDTO;
import com.ocmms.cmms.service.mapper.EffectiveCapabilityMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.EffectiveCapability}.
 */
@Service
@Transactional
public class EffectiveCapabilityServiceImpl implements EffectiveCapabilityService {

    private static final Logger LOG = LoggerFactory.getLogger(EffectiveCapabilityServiceImpl.class);

    private final EffectiveCapabilityRepository effectiveCapabilityRepository;

    private final EffectiveCapabilityMapper effectiveCapabilityMapper;

    public EffectiveCapabilityServiceImpl(
        EffectiveCapabilityRepository effectiveCapabilityRepository,
        EffectiveCapabilityMapper effectiveCapabilityMapper
    ) {
        this.effectiveCapabilityRepository = effectiveCapabilityRepository;
        this.effectiveCapabilityMapper = effectiveCapabilityMapper;
    }

    @Override
    public EffectiveCapabilityDTO save(EffectiveCapabilityDTO effectiveCapabilityDTO) {
        LOG.debug("Request to save EffectiveCapability : {}", effectiveCapabilityDTO);
        EffectiveCapability effectiveCapability = effectiveCapabilityMapper.toEntity(effectiveCapabilityDTO);
        effectiveCapability = effectiveCapabilityRepository.save(effectiveCapability);
        return effectiveCapabilityMapper.toDto(effectiveCapability);
    }

    @Override
    public EffectiveCapabilityDTO update(EffectiveCapabilityDTO effectiveCapabilityDTO) {
        LOG.debug("Request to update EffectiveCapability : {}", effectiveCapabilityDTO);
        EffectiveCapability effectiveCapability = effectiveCapabilityMapper.toEntity(effectiveCapabilityDTO);
        effectiveCapability.setIsPersisted();
        effectiveCapability = effectiveCapabilityRepository.save(effectiveCapability);
        return effectiveCapabilityMapper.toDto(effectiveCapability);
    }

    @Override
    public Optional<EffectiveCapabilityDTO> partialUpdate(EffectiveCapabilityDTO effectiveCapabilityDTO) {
        LOG.debug("Request to partially update EffectiveCapability : {}", effectiveCapabilityDTO);

        return effectiveCapabilityRepository
            .findById(effectiveCapabilityDTO.getId())
            .map(existingEffectiveCapability -> {
                effectiveCapabilityMapper.partialUpdate(existingEffectiveCapability, effectiveCapabilityDTO);

                return existingEffectiveCapability;
            })
            .map(effectiveCapabilityRepository::save)
            .map(effectiveCapabilityMapper::toDto);
    }

    public Page<EffectiveCapabilityDTO> findAllWithEagerRelationships(Pageable pageable) {
        return effectiveCapabilityRepository.findAllWithEagerRelationships(pageable).map(effectiveCapabilityMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EffectiveCapabilityDTO> findOne(Long id) {
        LOG.debug("Request to get EffectiveCapability : {}", id);
        return effectiveCapabilityRepository.findOneWithEagerRelationships(id).map(effectiveCapabilityMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete EffectiveCapability : {}", id);
        effectiveCapabilityRepository.deleteById(id);
    }
}
