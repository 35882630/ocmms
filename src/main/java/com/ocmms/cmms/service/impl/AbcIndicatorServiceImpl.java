package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.AbcIndicator;
import com.ocmms.cmms.repository.AbcIndicatorRepository;
import com.ocmms.cmms.service.AbcIndicatorService;
import com.ocmms.cmms.service.dto.AbcIndicatorDTO;
import com.ocmms.cmms.service.mapper.AbcIndicatorMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.AbcIndicator}.
 */
@Service
@Transactional
public class AbcIndicatorServiceImpl implements AbcIndicatorService {

    private static final Logger LOG = LoggerFactory.getLogger(AbcIndicatorServiceImpl.class);

    private final AbcIndicatorRepository abcIndicatorRepository;

    private final AbcIndicatorMapper abcIndicatorMapper;

    public AbcIndicatorServiceImpl(AbcIndicatorRepository abcIndicatorRepository, AbcIndicatorMapper abcIndicatorMapper) {
        this.abcIndicatorRepository = abcIndicatorRepository;
        this.abcIndicatorMapper = abcIndicatorMapper;
    }

    @Override
    public AbcIndicatorDTO save(AbcIndicatorDTO abcIndicatorDTO) {
        LOG.debug("Request to save AbcIndicator : {}", abcIndicatorDTO);
        AbcIndicator abcIndicator = abcIndicatorMapper.toEntity(abcIndicatorDTO);
        abcIndicator = abcIndicatorRepository.save(abcIndicator);
        return abcIndicatorMapper.toDto(abcIndicator);
    }

    @Override
    public AbcIndicatorDTO update(AbcIndicatorDTO abcIndicatorDTO) {
        LOG.debug("Request to update AbcIndicator : {}", abcIndicatorDTO);
        AbcIndicator abcIndicator = abcIndicatorMapper.toEntity(abcIndicatorDTO);
        abcIndicator.setIsPersisted();
        abcIndicator = abcIndicatorRepository.save(abcIndicator);
        return abcIndicatorMapper.toDto(abcIndicator);
    }

    @Override
    public Optional<AbcIndicatorDTO> partialUpdate(AbcIndicatorDTO abcIndicatorDTO) {
        LOG.debug("Request to partially update AbcIndicator : {}", abcIndicatorDTO);

        return abcIndicatorRepository
            .findById(abcIndicatorDTO.getId())
            .map(existingAbcIndicator -> {
                abcIndicatorMapper.partialUpdate(existingAbcIndicator, abcIndicatorDTO);

                return existingAbcIndicator;
            })
            .map(abcIndicatorRepository::save)
            .map(abcIndicatorMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AbcIndicatorDTO> findOne(Long id) {
        LOG.debug("Request to get AbcIndicator : {}", id);
        return abcIndicatorRepository.findById(id).map(abcIndicatorMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete AbcIndicator : {}", id);
        abcIndicatorRepository.deleteById(id);
    }
}
