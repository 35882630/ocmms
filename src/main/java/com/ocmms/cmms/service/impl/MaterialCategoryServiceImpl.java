package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.MaterialCategory;
import com.ocmms.cmms.repository.MaterialCategoryRepository;
import com.ocmms.cmms.service.MaterialCategoryService;
import com.ocmms.cmms.service.dto.MaterialCategoryDTO;
import com.ocmms.cmms.service.mapper.MaterialCategoryMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.MaterialCategory}.
 */
@Service
@Transactional
public class MaterialCategoryServiceImpl implements MaterialCategoryService {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialCategoryServiceImpl.class);

    private final MaterialCategoryRepository materialCategoryRepository;

    private final MaterialCategoryMapper materialCategoryMapper;

    public MaterialCategoryServiceImpl(
        MaterialCategoryRepository materialCategoryRepository,
        MaterialCategoryMapper materialCategoryMapper
    ) {
        this.materialCategoryRepository = materialCategoryRepository;
        this.materialCategoryMapper = materialCategoryMapper;
    }

    @Override
    public MaterialCategoryDTO save(MaterialCategoryDTO materialCategoryDTO) {
        LOG.debug("Request to save MaterialCategory : {}", materialCategoryDTO);
        MaterialCategory materialCategory = materialCategoryMapper.toEntity(materialCategoryDTO);
        materialCategory = materialCategoryRepository.save(materialCategory);
        return materialCategoryMapper.toDto(materialCategory);
    }

    @Override
    public MaterialCategoryDTO update(MaterialCategoryDTO materialCategoryDTO) {
        LOG.debug("Request to update MaterialCategory : {}", materialCategoryDTO);
        MaterialCategory materialCategory = materialCategoryMapper.toEntity(materialCategoryDTO);
        materialCategory.setIsPersisted();
        materialCategory = materialCategoryRepository.save(materialCategory);
        return materialCategoryMapper.toDto(materialCategory);
    }

    @Override
    public Optional<MaterialCategoryDTO> partialUpdate(MaterialCategoryDTO materialCategoryDTO) {
        LOG.debug("Request to partially update MaterialCategory : {}", materialCategoryDTO);

        return materialCategoryRepository
            .findById(materialCategoryDTO.getId())
            .map(existingMaterialCategory -> {
                materialCategoryMapper.partialUpdate(existingMaterialCategory, materialCategoryDTO);

                return existingMaterialCategory;
            })
            .map(materialCategoryRepository::save)
            .map(materialCategoryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MaterialCategoryDTO> findOne(Long id) {
        LOG.debug("Request to get MaterialCategory : {}", id);
        return materialCategoryRepository.findById(id).map(materialCategoryMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MaterialCategory : {}", id);
        materialCategoryRepository.deleteById(id);
    }
}
