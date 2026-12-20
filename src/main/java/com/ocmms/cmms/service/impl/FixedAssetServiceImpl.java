package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.FixedAsset;
import com.ocmms.cmms.repository.FixedAssetRepository;
import com.ocmms.cmms.service.FixedAssetService;
import com.ocmms.cmms.service.dto.FixedAssetDTO;
import com.ocmms.cmms.service.mapper.FixedAssetMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.FixedAsset}.
 */
@Service
@Transactional
public class FixedAssetServiceImpl implements FixedAssetService {

    private static final Logger LOG = LoggerFactory.getLogger(FixedAssetServiceImpl.class);

    private final FixedAssetRepository fixedAssetRepository;

    private final FixedAssetMapper fixedAssetMapper;

    public FixedAssetServiceImpl(FixedAssetRepository fixedAssetRepository, FixedAssetMapper fixedAssetMapper) {
        this.fixedAssetRepository = fixedAssetRepository;
        this.fixedAssetMapper = fixedAssetMapper;
    }

    @Override
    public FixedAssetDTO save(FixedAssetDTO fixedAssetDTO) {
        LOG.debug("Request to save FixedAsset : {}", fixedAssetDTO);
        FixedAsset fixedAsset = fixedAssetMapper.toEntity(fixedAssetDTO);
        fixedAsset = fixedAssetRepository.save(fixedAsset);
        return fixedAssetMapper.toDto(fixedAsset);
    }

    @Override
    public FixedAssetDTO update(FixedAssetDTO fixedAssetDTO) {
        LOG.debug("Request to update FixedAsset : {}", fixedAssetDTO);
        FixedAsset fixedAsset = fixedAssetMapper.toEntity(fixedAssetDTO);
        fixedAsset.setIsPersisted();
        fixedAsset = fixedAssetRepository.save(fixedAsset);
        return fixedAssetMapper.toDto(fixedAsset);
    }

    @Override
    public Optional<FixedAssetDTO> partialUpdate(FixedAssetDTO fixedAssetDTO) {
        LOG.debug("Request to partially update FixedAsset : {}", fixedAssetDTO);

        return fixedAssetRepository
            .findById(fixedAssetDTO.getId())
            .map(existingFixedAsset -> {
                fixedAssetMapper.partialUpdate(existingFixedAsset, fixedAssetDTO);

                return existingFixedAsset;
            })
            .map(fixedAssetRepository::save)
            .map(fixedAssetMapper::toDto);
    }

    public Page<FixedAssetDTO> findAllWithEagerRelationships(Pageable pageable) {
        return fixedAssetRepository.findAllWithEagerRelationships(pageable).map(fixedAssetMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<FixedAssetDTO> findOne(Long id) {
        LOG.debug("Request to get FixedAsset : {}", id);
        return fixedAssetRepository.findOneWithEagerRelationships(id).map(fixedAssetMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete FixedAsset : {}", id);
        fixedAssetRepository.deleteById(id);
    }
}
