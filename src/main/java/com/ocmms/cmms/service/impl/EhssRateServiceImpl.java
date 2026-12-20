package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.EhssRate;
import com.ocmms.cmms.repository.EhssRateRepository;
import com.ocmms.cmms.service.EhssRateService;
import com.ocmms.cmms.service.dto.EhssRateDTO;
import com.ocmms.cmms.service.mapper.EhssRateMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.EhssRate}.
 */
@Service
@Transactional
public class EhssRateServiceImpl implements EhssRateService {

    private static final Logger LOG = LoggerFactory.getLogger(EhssRateServiceImpl.class);

    private final EhssRateRepository ehssRateRepository;

    private final EhssRateMapper ehssRateMapper;

    public EhssRateServiceImpl(EhssRateRepository ehssRateRepository, EhssRateMapper ehssRateMapper) {
        this.ehssRateRepository = ehssRateRepository;
        this.ehssRateMapper = ehssRateMapper;
    }

    @Override
    public EhssRateDTO save(EhssRateDTO ehssRateDTO) {
        LOG.debug("Request to save EhssRate : {}", ehssRateDTO);
        EhssRate ehssRate = ehssRateMapper.toEntity(ehssRateDTO);
        ehssRate = ehssRateRepository.save(ehssRate);
        return ehssRateMapper.toDto(ehssRate);
    }

    @Override
    public EhssRateDTO update(EhssRateDTO ehssRateDTO) {
        LOG.debug("Request to update EhssRate : {}", ehssRateDTO);
        EhssRate ehssRate = ehssRateMapper.toEntity(ehssRateDTO);
        ehssRate.setIsPersisted();
        ehssRate = ehssRateRepository.save(ehssRate);
        return ehssRateMapper.toDto(ehssRate);
    }

    @Override
    public Optional<EhssRateDTO> partialUpdate(EhssRateDTO ehssRateDTO) {
        LOG.debug("Request to partially update EhssRate : {}", ehssRateDTO);

        return ehssRateRepository
            .findById(ehssRateDTO.getId())
            .map(existingEhssRate -> {
                ehssRateMapper.partialUpdate(existingEhssRate, ehssRateDTO);

                return existingEhssRate;
            })
            .map(ehssRateRepository::save)
            .map(ehssRateMapper::toDto);
    }

    public Page<EhssRateDTO> findAllWithEagerRelationships(Pageable pageable) {
        return ehssRateRepository.findAllWithEagerRelationships(pageable).map(ehssRateMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EhssRateDTO> findOne(Long id) {
        LOG.debug("Request to get EhssRate : {}", id);
        return ehssRateRepository.findOneWithEagerRelationships(id).map(ehssRateMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete EhssRate : {}", id);
        ehssRateRepository.deleteById(id);
    }
}
