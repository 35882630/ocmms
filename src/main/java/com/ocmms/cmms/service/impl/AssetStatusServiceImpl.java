package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.AssetStatus;
import com.ocmms.cmms.repository.AssetStatusRepository;
import com.ocmms.cmms.service.AssetStatusService;
import com.ocmms.cmms.service.dto.AssetStatusDTO;
import com.ocmms.cmms.service.mapper.AssetStatusMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.AssetStatus}.
 */
@Service
@Transactional
public class AssetStatusServiceImpl implements AssetStatusService {

    private static final Logger LOG = LoggerFactory.getLogger(AssetStatusServiceImpl.class);

    private final AssetStatusRepository assetStatusRepository;

    private final AssetStatusMapper assetStatusMapper;

    public AssetStatusServiceImpl(AssetStatusRepository assetStatusRepository, AssetStatusMapper assetStatusMapper) {
        this.assetStatusRepository = assetStatusRepository;
        this.assetStatusMapper = assetStatusMapper;
    }

    @Override
    public AssetStatusDTO save(AssetStatusDTO assetStatusDTO) {
        LOG.debug("Request to save AssetStatus : {}", assetStatusDTO);
        AssetStatus assetStatus = assetStatusMapper.toEntity(assetStatusDTO);
        assetStatus = assetStatusRepository.save(assetStatus);
        return assetStatusMapper.toDto(assetStatus);
    }

    @Override
    public AssetStatusDTO update(AssetStatusDTO assetStatusDTO) {
        LOG.debug("Request to update AssetStatus : {}", assetStatusDTO);
        AssetStatus assetStatus = assetStatusMapper.toEntity(assetStatusDTO);
        assetStatus.setIsPersisted();
        assetStatus = assetStatusRepository.save(assetStatus);
        return assetStatusMapper.toDto(assetStatus);
    }

    @Override
    public Optional<AssetStatusDTO> partialUpdate(AssetStatusDTO assetStatusDTO) {
        LOG.debug("Request to partially update AssetStatus : {}", assetStatusDTO);

        return assetStatusRepository
            .findById(assetStatusDTO.getId())
            .map(existingAssetStatus -> {
                assetStatusMapper.partialUpdate(existingAssetStatus, assetStatusDTO);

                return existingAssetStatus;
            })
            .map(assetStatusRepository::save)
            .map(assetStatusMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AssetStatusDTO> findOne(Long id) {
        LOG.debug("Request to get AssetStatus : {}", id);
        return assetStatusRepository.findById(id).map(assetStatusMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete AssetStatus : {}", id);
        assetStatusRepository.deleteById(id);
    }
}
