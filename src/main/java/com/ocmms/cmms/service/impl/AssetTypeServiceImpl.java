package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.AssetType;
import com.ocmms.cmms.repository.AssetTypeRepository;
import com.ocmms.cmms.service.AssetTypeService;
import com.ocmms.cmms.service.dto.AssetTypeDTO;
import com.ocmms.cmms.service.mapper.AssetTypeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.AssetType}.
 */
@Service
@Transactional
public class AssetTypeServiceImpl implements AssetTypeService {

    private static final Logger LOG = LoggerFactory.getLogger(AssetTypeServiceImpl.class);

    private final AssetTypeRepository assetTypeRepository;

    private final AssetTypeMapper assetTypeMapper;

    public AssetTypeServiceImpl(AssetTypeRepository assetTypeRepository, AssetTypeMapper assetTypeMapper) {
        this.assetTypeRepository = assetTypeRepository;
        this.assetTypeMapper = assetTypeMapper;
    }

    @Override
    public AssetTypeDTO save(AssetTypeDTO assetTypeDTO) {
        LOG.debug("Request to save AssetType : {}", assetTypeDTO);
        AssetType assetType = assetTypeMapper.toEntity(assetTypeDTO);
        assetType = assetTypeRepository.save(assetType);
        return assetTypeMapper.toDto(assetType);
    }

    @Override
    public AssetTypeDTO update(AssetTypeDTO assetTypeDTO) {
        LOG.debug("Request to update AssetType : {}", assetTypeDTO);
        AssetType assetType = assetTypeMapper.toEntity(assetTypeDTO);
        assetType.setIsPersisted();
        assetType = assetTypeRepository.save(assetType);
        return assetTypeMapper.toDto(assetType);
    }

    @Override
    public Optional<AssetTypeDTO> partialUpdate(AssetTypeDTO assetTypeDTO) {
        LOG.debug("Request to partially update AssetType : {}", assetTypeDTO);

        return assetTypeRepository
            .findById(assetTypeDTO.getId())
            .map(existingAssetType -> {
                assetTypeMapper.partialUpdate(existingAssetType, assetTypeDTO);

                return existingAssetType;
            })
            .map(assetTypeRepository::save)
            .map(assetTypeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<AssetTypeDTO> findOne(Long id) {
        LOG.debug("Request to get AssetType : {}", id);
        return assetTypeRepository.findById(id).map(assetTypeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete AssetType : {}", id);
        assetTypeRepository.deleteById(id);
    }
}
