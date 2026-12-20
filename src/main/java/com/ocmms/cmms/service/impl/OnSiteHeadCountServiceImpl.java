package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.OnSiteHeadCount;
import com.ocmms.cmms.repository.OnSiteHeadCountRepository;
import com.ocmms.cmms.service.OnSiteHeadCountService;
import com.ocmms.cmms.service.dto.OnSiteHeadCountDTO;
import com.ocmms.cmms.service.mapper.OnSiteHeadCountMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.OnSiteHeadCount}.
 */
@Service
@Transactional
public class OnSiteHeadCountServiceImpl implements OnSiteHeadCountService {

    private static final Logger LOG = LoggerFactory.getLogger(OnSiteHeadCountServiceImpl.class);

    private final OnSiteHeadCountRepository onSiteHeadCountRepository;

    private final OnSiteHeadCountMapper onSiteHeadCountMapper;

    public OnSiteHeadCountServiceImpl(OnSiteHeadCountRepository onSiteHeadCountRepository, OnSiteHeadCountMapper onSiteHeadCountMapper) {
        this.onSiteHeadCountRepository = onSiteHeadCountRepository;
        this.onSiteHeadCountMapper = onSiteHeadCountMapper;
    }

    @Override
    public OnSiteHeadCountDTO save(OnSiteHeadCountDTO onSiteHeadCountDTO) {
        LOG.debug("Request to save OnSiteHeadCount : {}", onSiteHeadCountDTO);
        OnSiteHeadCount onSiteHeadCount = onSiteHeadCountMapper.toEntity(onSiteHeadCountDTO);
        onSiteHeadCount = onSiteHeadCountRepository.save(onSiteHeadCount);
        return onSiteHeadCountMapper.toDto(onSiteHeadCount);
    }

    @Override
    public OnSiteHeadCountDTO update(OnSiteHeadCountDTO onSiteHeadCountDTO) {
        LOG.debug("Request to update OnSiteHeadCount : {}", onSiteHeadCountDTO);
        OnSiteHeadCount onSiteHeadCount = onSiteHeadCountMapper.toEntity(onSiteHeadCountDTO);
        onSiteHeadCount.setIsPersisted();
        onSiteHeadCount = onSiteHeadCountRepository.save(onSiteHeadCount);
        return onSiteHeadCountMapper.toDto(onSiteHeadCount);
    }

    @Override
    public Optional<OnSiteHeadCountDTO> partialUpdate(OnSiteHeadCountDTO onSiteHeadCountDTO) {
        LOG.debug("Request to partially update OnSiteHeadCount : {}", onSiteHeadCountDTO);

        return onSiteHeadCountRepository
            .findById(onSiteHeadCountDTO.getId())
            .map(existingOnSiteHeadCount -> {
                onSiteHeadCountMapper.partialUpdate(existingOnSiteHeadCount, onSiteHeadCountDTO);

                return existingOnSiteHeadCount;
            })
            .map(onSiteHeadCountRepository::save)
            .map(onSiteHeadCountMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OnSiteHeadCountDTO> findOne(Long id) {
        LOG.debug("Request to get OnSiteHeadCount : {}", id);
        return onSiteHeadCountRepository.findById(id).map(onSiteHeadCountMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete OnSiteHeadCount : {}", id);
        onSiteHeadCountRepository.deleteById(id);
    }
}
