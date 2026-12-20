package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.OtDataSource;
import com.ocmms.cmms.repository.OtDataSourceRepository;
import com.ocmms.cmms.service.OtDataSourceService;
import com.ocmms.cmms.service.dto.OtDataSourceDTO;
import com.ocmms.cmms.service.mapper.OtDataSourceMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.OtDataSource}.
 */
@Service
@Transactional
public class OtDataSourceServiceImpl implements OtDataSourceService {

    private static final Logger LOG = LoggerFactory.getLogger(OtDataSourceServiceImpl.class);

    private final OtDataSourceRepository otDataSourceRepository;

    private final OtDataSourceMapper otDataSourceMapper;

    public OtDataSourceServiceImpl(OtDataSourceRepository otDataSourceRepository, OtDataSourceMapper otDataSourceMapper) {
        this.otDataSourceRepository = otDataSourceRepository;
        this.otDataSourceMapper = otDataSourceMapper;
    }

    @Override
    public OtDataSourceDTO save(OtDataSourceDTO otDataSourceDTO) {
        LOG.debug("Request to save OtDataSource : {}", otDataSourceDTO);
        OtDataSource otDataSource = otDataSourceMapper.toEntity(otDataSourceDTO);
        otDataSource = otDataSourceRepository.save(otDataSource);
        return otDataSourceMapper.toDto(otDataSource);
    }

    @Override
    public OtDataSourceDTO update(OtDataSourceDTO otDataSourceDTO) {
        LOG.debug("Request to update OtDataSource : {}", otDataSourceDTO);
        OtDataSource otDataSource = otDataSourceMapper.toEntity(otDataSourceDTO);
        otDataSource.setIsPersisted();
        otDataSource = otDataSourceRepository.save(otDataSource);
        return otDataSourceMapper.toDto(otDataSource);
    }

    @Override
    public Optional<OtDataSourceDTO> partialUpdate(OtDataSourceDTO otDataSourceDTO) {
        LOG.debug("Request to partially update OtDataSource : {}", otDataSourceDTO);

        return otDataSourceRepository
            .findById(otDataSourceDTO.getId())
            .map(existingOtDataSource -> {
                otDataSourceMapper.partialUpdate(existingOtDataSource, otDataSourceDTO);

                return existingOtDataSource;
            })
            .map(otDataSourceRepository::save)
            .map(otDataSourceMapper::toDto);
    }

    public Page<OtDataSourceDTO> findAllWithEagerRelationships(Pageable pageable) {
        return otDataSourceRepository.findAllWithEagerRelationships(pageable).map(otDataSourceMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<OtDataSourceDTO> findOne(Long id) {
        LOG.debug("Request to get OtDataSource : {}", id);
        return otDataSourceRepository.findOneWithEagerRelationships(id).map(otDataSourceMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete OtDataSource : {}", id);
        otDataSourceRepository.deleteById(id);
    }
}
