package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.MaterialInventoryCountItem;
import com.ocmms.cmms.repository.MaterialInventoryCountItemRepository;
import com.ocmms.cmms.service.MaterialInventoryCountItemService;
import com.ocmms.cmms.service.dto.MaterialInventoryCountItemDTO;
import com.ocmms.cmms.service.mapper.MaterialInventoryCountItemMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.MaterialInventoryCountItem}.
 */
@Service
@Transactional
public class MaterialInventoryCountItemServiceImpl implements MaterialInventoryCountItemService {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialInventoryCountItemServiceImpl.class);

    private final MaterialInventoryCountItemRepository materialInventoryCountItemRepository;

    private final MaterialInventoryCountItemMapper materialInventoryCountItemMapper;

    public MaterialInventoryCountItemServiceImpl(
        MaterialInventoryCountItemRepository materialInventoryCountItemRepository,
        MaterialInventoryCountItemMapper materialInventoryCountItemMapper
    ) {
        this.materialInventoryCountItemRepository = materialInventoryCountItemRepository;
        this.materialInventoryCountItemMapper = materialInventoryCountItemMapper;
    }

    @Override
    public MaterialInventoryCountItemDTO save(MaterialInventoryCountItemDTO materialInventoryCountItemDTO) {
        LOG.debug("Request to save MaterialInventoryCountItem : {}", materialInventoryCountItemDTO);
        MaterialInventoryCountItem materialInventoryCountItem = materialInventoryCountItemMapper.toEntity(materialInventoryCountItemDTO);
        materialInventoryCountItem = materialInventoryCountItemRepository.save(materialInventoryCountItem);
        return materialInventoryCountItemMapper.toDto(materialInventoryCountItem);
    }

    @Override
    public MaterialInventoryCountItemDTO update(MaterialInventoryCountItemDTO materialInventoryCountItemDTO) {
        LOG.debug("Request to update MaterialInventoryCountItem : {}", materialInventoryCountItemDTO);
        MaterialInventoryCountItem materialInventoryCountItem = materialInventoryCountItemMapper.toEntity(materialInventoryCountItemDTO);
        materialInventoryCountItem.setIsPersisted();
        materialInventoryCountItem = materialInventoryCountItemRepository.save(materialInventoryCountItem);
        return materialInventoryCountItemMapper.toDto(materialInventoryCountItem);
    }

    @Override
    public Optional<MaterialInventoryCountItemDTO> partialUpdate(MaterialInventoryCountItemDTO materialInventoryCountItemDTO) {
        LOG.debug("Request to partially update MaterialInventoryCountItem : {}", materialInventoryCountItemDTO);

        return materialInventoryCountItemRepository
            .findById(materialInventoryCountItemDTO.getId())
            .map(existingMaterialInventoryCountItem -> {
                materialInventoryCountItemMapper.partialUpdate(existingMaterialInventoryCountItem, materialInventoryCountItemDTO);

                return existingMaterialInventoryCountItem;
            })
            .map(materialInventoryCountItemRepository::save)
            .map(materialInventoryCountItemMapper::toDto);
    }

    public Page<MaterialInventoryCountItemDTO> findAllWithEagerRelationships(Pageable pageable) {
        return materialInventoryCountItemRepository.findAllWithEagerRelationships(pageable).map(materialInventoryCountItemMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MaterialInventoryCountItemDTO> findOne(Long id) {
        LOG.debug("Request to get MaterialInventoryCountItem : {}", id);
        return materialInventoryCountItemRepository.findOneWithEagerRelationships(id).map(materialInventoryCountItemMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MaterialInventoryCountItem : {}", id);
        materialInventoryCountItemRepository.deleteById(id);
    }
}
