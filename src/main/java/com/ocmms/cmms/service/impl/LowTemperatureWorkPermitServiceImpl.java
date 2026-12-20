package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.LowTemperatureWorkPermit;
import com.ocmms.cmms.repository.LowTemperatureWorkPermitRepository;
import com.ocmms.cmms.service.LowTemperatureWorkPermitService;
import com.ocmms.cmms.service.dto.LowTemperatureWorkPermitDTO;
import com.ocmms.cmms.service.mapper.LowTemperatureWorkPermitMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.LowTemperatureWorkPermit}.
 */
@Service
@Transactional
public class LowTemperatureWorkPermitServiceImpl implements LowTemperatureWorkPermitService {

    private static final Logger LOG = LoggerFactory.getLogger(LowTemperatureWorkPermitServiceImpl.class);

    private final LowTemperatureWorkPermitRepository lowTemperatureWorkPermitRepository;

    private final LowTemperatureWorkPermitMapper lowTemperatureWorkPermitMapper;

    public LowTemperatureWorkPermitServiceImpl(
        LowTemperatureWorkPermitRepository lowTemperatureWorkPermitRepository,
        LowTemperatureWorkPermitMapper lowTemperatureWorkPermitMapper
    ) {
        this.lowTemperatureWorkPermitRepository = lowTemperatureWorkPermitRepository;
        this.lowTemperatureWorkPermitMapper = lowTemperatureWorkPermitMapper;
    }

    @Override
    public LowTemperatureWorkPermitDTO save(LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO) {
        LOG.debug("Request to save LowTemperatureWorkPermit : {}", lowTemperatureWorkPermitDTO);
        LowTemperatureWorkPermit lowTemperatureWorkPermit = lowTemperatureWorkPermitMapper.toEntity(lowTemperatureWorkPermitDTO);
        lowTemperatureWorkPermit = lowTemperatureWorkPermitRepository.save(lowTemperatureWorkPermit);
        return lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);
    }

    @Override
    public LowTemperatureWorkPermitDTO update(LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO) {
        LOG.debug("Request to update LowTemperatureWorkPermit : {}", lowTemperatureWorkPermitDTO);
        LowTemperatureWorkPermit lowTemperatureWorkPermit = lowTemperatureWorkPermitMapper.toEntity(lowTemperatureWorkPermitDTO);
        lowTemperatureWorkPermit.setIsPersisted();
        lowTemperatureWorkPermit = lowTemperatureWorkPermitRepository.save(lowTemperatureWorkPermit);
        return lowTemperatureWorkPermitMapper.toDto(lowTemperatureWorkPermit);
    }

    @Override
    public Optional<LowTemperatureWorkPermitDTO> partialUpdate(LowTemperatureWorkPermitDTO lowTemperatureWorkPermitDTO) {
        LOG.debug("Request to partially update LowTemperatureWorkPermit : {}", lowTemperatureWorkPermitDTO);

        return lowTemperatureWorkPermitRepository
            .findById(lowTemperatureWorkPermitDTO.getId())
            .map(existingLowTemperatureWorkPermit -> {
                lowTemperatureWorkPermitMapper.partialUpdate(existingLowTemperatureWorkPermit, lowTemperatureWorkPermitDTO);

                return existingLowTemperatureWorkPermit;
            })
            .map(lowTemperatureWorkPermitRepository::save)
            .map(lowTemperatureWorkPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<LowTemperatureWorkPermitDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all LowTemperatureWorkPermits");
        return lowTemperatureWorkPermitRepository.findAll(pageable).map(lowTemperatureWorkPermitMapper::toDto);
    }

    public Page<LowTemperatureWorkPermitDTO> findAllWithEagerRelationships(Pageable pageable) {
        return lowTemperatureWorkPermitRepository.findAllWithEagerRelationships(pageable).map(lowTemperatureWorkPermitMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<LowTemperatureWorkPermitDTO> findOne(Long id) {
        LOG.debug("Request to get LowTemperatureWorkPermit : {}", id);
        return lowTemperatureWorkPermitRepository.findOneWithEagerRelationships(id).map(lowTemperatureWorkPermitMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete LowTemperatureWorkPermit : {}", id);
        lowTemperatureWorkPermitRepository.deleteById(id);
    }
}
