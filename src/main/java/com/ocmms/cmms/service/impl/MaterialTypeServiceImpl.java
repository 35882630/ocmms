package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.MaterialType;
import com.ocmms.cmms.repository.MaterialTypeRepository;
import com.ocmms.cmms.service.MaterialTypeService;
import com.ocmms.cmms.service.dto.MaterialTypeDTO;
import com.ocmms.cmms.service.mapper.MaterialTypeMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.MaterialType}.
 */
@Service
@Transactional
public class MaterialTypeServiceImpl implements MaterialTypeService {

    private static final Logger LOG = LoggerFactory.getLogger(MaterialTypeServiceImpl.class);

    private final MaterialTypeRepository materialTypeRepository;

    private final MaterialTypeMapper materialTypeMapper;

    public MaterialTypeServiceImpl(MaterialTypeRepository materialTypeRepository, MaterialTypeMapper materialTypeMapper) {
        this.materialTypeRepository = materialTypeRepository;
        this.materialTypeMapper = materialTypeMapper;
    }

    @Override
    public MaterialTypeDTO save(MaterialTypeDTO materialTypeDTO) {
        LOG.debug("Request to save MaterialType : {}", materialTypeDTO);
        MaterialType materialType = materialTypeMapper.toEntity(materialTypeDTO);
        materialType = materialTypeRepository.save(materialType);
        return materialTypeMapper.toDto(materialType);
    }

    @Override
    public MaterialTypeDTO update(MaterialTypeDTO materialTypeDTO) {
        LOG.debug("Request to update MaterialType : {}", materialTypeDTO);
        MaterialType materialType = materialTypeMapper.toEntity(materialTypeDTO);
        materialType.setIsPersisted();
        materialType = materialTypeRepository.save(materialType);
        return materialTypeMapper.toDto(materialType);
    }

    @Override
    public Optional<MaterialTypeDTO> partialUpdate(MaterialTypeDTO materialTypeDTO) {
        LOG.debug("Request to partially update MaterialType : {}", materialTypeDTO);

        return materialTypeRepository
            .findById(materialTypeDTO.getId())
            .map(existingMaterialType -> {
                materialTypeMapper.partialUpdate(existingMaterialType, materialTypeDTO);

                return existingMaterialType;
            })
            .map(materialTypeRepository::save)
            .map(materialTypeMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MaterialTypeDTO> findOne(Long id) {
        LOG.debug("Request to get MaterialType : {}", id);
        return materialTypeRepository.findById(id).map(materialTypeMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete MaterialType : {}", id);
        materialTypeRepository.deleteById(id);
    }
}
