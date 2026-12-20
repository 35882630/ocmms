package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.MaterialInventoryCount;
import com.ocmms.cmms.repository.MaterialInventoryCountRepository;
import com.ocmms.cmms.service.MaterialInventoryCountService;
import com.ocmms.cmms.service.dto.MaterialInventoryCountDTO;
import com.ocmms.cmms.service.mapper.MaterialInventoryCountMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.MaterialInventoryCount}.
 */
@Service
@Transactional
public class MaterialInventoryCountServiceImpl implements MaterialInventoryCountService {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialInventoryCountServiceImpl.class);

    private final MaterialInventoryCountRepository materialInventoryCountRepository;

    private final MaterialInventoryCountMapper materialInventoryCountMapper;

    public MaterialInventoryCountServiceImpl(
        MaterialInventoryCountRepository materialInventoryCountRepository,
        MaterialInventoryCountMapper materialInventoryCountMapper
    ) {
        this.materialInventoryCountRepository = materialInventoryCountRepository;
        this.materialInventoryCountMapper = materialInventoryCountMapper;
    }

    @Override
    public MaterialInventoryCountDTO save(MaterialInventoryCountDTO materialInventoryCountDTO) {
        LOG.debug("Request to save MaterialInventoryCount : {}", materialInventoryCountDTO);
        MaterialInventoryCount materialInventoryCount = materialInventoryCountMapper.toEntity(materialInventoryCountDTO);
        materialInventoryCount = materialInventoryCountRepository.save(materialInventoryCount);
        return materialInventoryCountMapper.toDto(materialInventoryCount);
    }

    @Override
    public MaterialInventoryCountDTO update(MaterialInventoryCountDTO materialInventoryCountDTO) {
        LOG.debug("Request to update MaterialInventoryCount : {}", materialInventoryCountDTO);
        MaterialInventoryCount materialInventoryCount = materialInventoryCountMapper.toEntity(materialInventoryCountDTO);
        materialInventoryCount.setIsPersisted();
        materialInventoryCount = materialInventoryCountRepository.save(materialInventoryCount);
        return materialInventoryCountMapper.toDto(materialInventoryCount);
    }

    @Override
    public Optional<MaterialInventoryCountDTO> partialUpdate(MaterialInventoryCountDTO materialInventoryCountDTO) {
        LOG.debug("Request to partially update MaterialInventoryCount : {}", materialInventoryCountDTO);

        return materialInventoryCountRepository
            .findById(materialInventoryCountDTO.getId())
            .map(existingMaterialInventoryCount -> {
                materialInventoryCountMapper.partialUpdate(existingMaterialInventoryCount, materialInventoryCountDTO);

                return existingMaterialInventoryCount;
            })
            .map(materialInventoryCountRepository::save)
            .map(materialInventoryCountMapper::toDto);
    }

    public Page<MaterialInventoryCountDTO> findAllWithEagerRelationships(Pageable pageable) {
        return materialInventoryCountRepository.findAllWithEagerRelationships(pageable).map(materialInventoryCountMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MaterialInventoryCountDTO> findOne(Long id) {
        LOG.debug("Request to get MaterialInventoryCount : {}", id);
        return materialInventoryCountRepository.findOneWithEagerRelationships(id).map(materialInventoryCountMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MaterialInventoryCount : {}", id);
        materialInventoryCountRepository.deleteById(id);
    }
}
