package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.FixedAssetInventory;
import com.ocmms.cmms.repository.FixedAssetInventoryRepository;
import com.ocmms.cmms.service.FixedAssetInventoryService;
import com.ocmms.cmms.service.dto.FixedAssetInventoryDTO;
import com.ocmms.cmms.service.mapper.FixedAssetInventoryMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.FixedAssetInventory}.
 */
@Service
@Transactional
public class FixedAssetInventoryServiceImpl implements FixedAssetInventoryService {

    private static final Logger LOG = LoggerFactory.getLogger(FixedAssetInventoryServiceImpl.class);

    private final FixedAssetInventoryRepository fixedAssetInventoryRepository;

    private final FixedAssetInventoryMapper fixedAssetInventoryMapper;

    public FixedAssetInventoryServiceImpl(
        FixedAssetInventoryRepository fixedAssetInventoryRepository,
        FixedAssetInventoryMapper fixedAssetInventoryMapper
    ) {
        this.fixedAssetInventoryRepository = fixedAssetInventoryRepository;
        this.fixedAssetInventoryMapper = fixedAssetInventoryMapper;
    }

    @Override
    public FixedAssetInventoryDTO save(FixedAssetInventoryDTO fixedAssetInventoryDTO) {
        LOG.debug("Request to save FixedAssetInventory : {}", fixedAssetInventoryDTO);
        FixedAssetInventory fixedAssetInventory = fixedAssetInventoryMapper.toEntity(fixedAssetInventoryDTO);
        fixedAssetInventory = fixedAssetInventoryRepository.save(fixedAssetInventory);
        return fixedAssetInventoryMapper.toDto(fixedAssetInventory);
    }

    @Override
    public FixedAssetInventoryDTO update(FixedAssetInventoryDTO fixedAssetInventoryDTO) {
        LOG.debug("Request to update FixedAssetInventory : {}", fixedAssetInventoryDTO);
        FixedAssetInventory fixedAssetInventory = fixedAssetInventoryMapper.toEntity(fixedAssetInventoryDTO);
        fixedAssetInventory.setIsPersisted();
        fixedAssetInventory = fixedAssetInventoryRepository.save(fixedAssetInventory);
        return fixedAssetInventoryMapper.toDto(fixedAssetInventory);
    }

    @Override
    public Optional<FixedAssetInventoryDTO> partialUpdate(FixedAssetInventoryDTO fixedAssetInventoryDTO) {
        LOG.debug("Request to partially update FixedAssetInventory : {}", fixedAssetInventoryDTO);

        return fixedAssetInventoryRepository
            .findById(fixedAssetInventoryDTO.getId())
            .map(existingFixedAssetInventory -> {
                fixedAssetInventoryMapper.partialUpdate(existingFixedAssetInventory, fixedAssetInventoryDTO);

                return existingFixedAssetInventory;
            })
            .map(fixedAssetInventoryRepository::save)
            .map(fixedAssetInventoryMapper::toDto);
    }

    public Page<FixedAssetInventoryDTO> findAllWithEagerRelationships(Pageable pageable) {
        return fixedAssetInventoryRepository.findAllWithEagerRelationships(pageable).map(fixedAssetInventoryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<FixedAssetInventoryDTO> findOne(Long id) {
        LOG.debug("Request to get FixedAssetInventory : {}", id);
        return fixedAssetInventoryRepository.findOneWithEagerRelationships(id).map(fixedAssetInventoryMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete FixedAssetInventory : {}", id);
        fixedAssetInventoryRepository.deleteById(id);
    }
}
