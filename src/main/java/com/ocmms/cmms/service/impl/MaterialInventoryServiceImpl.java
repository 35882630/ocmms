package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.MaterialInventory;
import com.ocmms.cmms.repository.MaterialInventoryRepository;
import com.ocmms.cmms.service.MaterialInventoryService;
import com.ocmms.cmms.service.dto.MaterialInventoryDTO;
import com.ocmms.cmms.service.mapper.MaterialInventoryMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.MaterialInventory}.
 */
@Service
@Transactional
public class MaterialInventoryServiceImpl implements MaterialInventoryService {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialInventoryServiceImpl.class);

    private final MaterialInventoryRepository materialInventoryRepository;

    private final MaterialInventoryMapper materialInventoryMapper;

    public MaterialInventoryServiceImpl(
        MaterialInventoryRepository materialInventoryRepository,
        MaterialInventoryMapper materialInventoryMapper
    ) {
        this.materialInventoryRepository = materialInventoryRepository;
        this.materialInventoryMapper = materialInventoryMapper;
    }

    @Override
    public MaterialInventoryDTO save(MaterialInventoryDTO materialInventoryDTO) {
        LOG.debug("Request to save MaterialInventory : {}", materialInventoryDTO);
        MaterialInventory materialInventory = materialInventoryMapper.toEntity(materialInventoryDTO);
        materialInventory = materialInventoryRepository.save(materialInventory);
        return materialInventoryMapper.toDto(materialInventory);
    }

    @Override
    public MaterialInventoryDTO update(MaterialInventoryDTO materialInventoryDTO) {
        LOG.debug("Request to update MaterialInventory : {}", materialInventoryDTO);
        MaterialInventory materialInventory = materialInventoryMapper.toEntity(materialInventoryDTO);
        materialInventory.setIsPersisted();
        materialInventory = materialInventoryRepository.save(materialInventory);
        return materialInventoryMapper.toDto(materialInventory);
    }

    @Override
    public Optional<MaterialInventoryDTO> partialUpdate(MaterialInventoryDTO materialInventoryDTO) {
        LOG.debug("Request to partially update MaterialInventory : {}", materialInventoryDTO);

        return materialInventoryRepository
            .findById(materialInventoryDTO.getId())
            .map(existingMaterialInventory -> {
                materialInventoryMapper.partialUpdate(existingMaterialInventory, materialInventoryDTO);

                return existingMaterialInventory;
            })
            .map(materialInventoryRepository::save)
            .map(materialInventoryMapper::toDto);
    }

    public Page<MaterialInventoryDTO> findAllWithEagerRelationships(Pageable pageable) {
        return materialInventoryRepository.findAllWithEagerRelationships(pageable).map(materialInventoryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MaterialInventoryDTO> findOne(Long id) {
        LOG.debug("Request to get MaterialInventory : {}", id);
        return materialInventoryRepository.findOneWithEagerRelationships(id).map(materialInventoryMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MaterialInventory : {}", id);
        materialInventoryRepository.deleteById(id);
    }
}
