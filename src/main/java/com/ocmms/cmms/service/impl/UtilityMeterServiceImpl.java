package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.UtilityMeter;
import com.ocmms.cmms.repository.UtilityMeterRepository;
import com.ocmms.cmms.service.UtilityMeterService;
import com.ocmms.cmms.service.dto.UtilityMeterDTO;
import com.ocmms.cmms.service.mapper.UtilityMeterMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.UtilityMeter}.
 */
@Service
@Transactional
public class UtilityMeterServiceImpl implements UtilityMeterService {

    private static final Logger LOG = LoggerFactory.getLogger(UtilityMeterServiceImpl.class);

    private final UtilityMeterRepository utilityMeterRepository;

    private final UtilityMeterMapper utilityMeterMapper;

    public UtilityMeterServiceImpl(UtilityMeterRepository utilityMeterRepository, UtilityMeterMapper utilityMeterMapper) {
        this.utilityMeterRepository = utilityMeterRepository;
        this.utilityMeterMapper = utilityMeterMapper;
    }

    @Override
    public UtilityMeterDTO save(UtilityMeterDTO utilityMeterDTO) {
        LOG.debug("Request to save UtilityMeter : {}", utilityMeterDTO);
        UtilityMeter utilityMeter = utilityMeterMapper.toEntity(utilityMeterDTO);
        utilityMeter = utilityMeterRepository.save(utilityMeter);
        return utilityMeterMapper.toDto(utilityMeter);
    }

    @Override
    public UtilityMeterDTO update(UtilityMeterDTO utilityMeterDTO) {
        LOG.debug("Request to update UtilityMeter : {}", utilityMeterDTO);
        UtilityMeter utilityMeter = utilityMeterMapper.toEntity(utilityMeterDTO);
        utilityMeter.setIsPersisted();
        utilityMeter = utilityMeterRepository.save(utilityMeter);
        return utilityMeterMapper.toDto(utilityMeter);
    }

    @Override
    public Optional<UtilityMeterDTO> partialUpdate(UtilityMeterDTO utilityMeterDTO) {
        LOG.debug("Request to partially update UtilityMeter : {}", utilityMeterDTO);

        return utilityMeterRepository
            .findById(utilityMeterDTO.getId())
            .map(existingUtilityMeter -> {
                utilityMeterMapper.partialUpdate(existingUtilityMeter, utilityMeterDTO);

                return existingUtilityMeter;
            })
            .map(utilityMeterRepository::save)
            .map(utilityMeterMapper::toDto);
    }

    public Page<UtilityMeterDTO> findAllWithEagerRelationships(Pageable pageable) {
        return utilityMeterRepository.findAllWithEagerRelationships(pageable).map(utilityMeterMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<UtilityMeterDTO> findOne(Long id) {
        LOG.debug("Request to get UtilityMeter : {}", id);
        return utilityMeterRepository.findOneWithEagerRelationships(id).map(utilityMeterMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete UtilityMeter : {}", id);
        utilityMeterRepository.deleteById(id);
    }
}
