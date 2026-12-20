package com.ocmms.cmms.service.impl;

import com.ocmms.cmms.domain.EquipmentCategory;
import com.ocmms.cmms.repository.EquipmentCategoryRepository;
import com.ocmms.cmms.service.EquipmentCategoryService;
import com.ocmms.cmms.service.dto.EquipmentCategoryDTO;
import com.ocmms.cmms.service.mapper.EquipmentCategoryMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link com.ocmms.cmms.domain.EquipmentCategory}.
 */
@Service
@Transactional
public class EquipmentCategoryServiceImpl implements EquipmentCategoryService {

    private static final Logger LOG = LoggerFactory.getLogger(EquipmentCategoryServiceImpl.class);

    private final EquipmentCategoryRepository equipmentCategoryRepository;

    private final EquipmentCategoryMapper equipmentCategoryMapper;

    public EquipmentCategoryServiceImpl(
        EquipmentCategoryRepository equipmentCategoryRepository,
        EquipmentCategoryMapper equipmentCategoryMapper
    ) {
        this.equipmentCategoryRepository = equipmentCategoryRepository;
        this.equipmentCategoryMapper = equipmentCategoryMapper;
    }

    @Override
    public EquipmentCategoryDTO save(EquipmentCategoryDTO equipmentCategoryDTO) {
        LOG.debug("Request to save EquipmentCategory : {}", equipmentCategoryDTO);
        EquipmentCategory equipmentCategory = equipmentCategoryMapper.toEntity(equipmentCategoryDTO);
        equipmentCategory = equipmentCategoryRepository.save(equipmentCategory);
        return equipmentCategoryMapper.toDto(equipmentCategory);
    }

    @Override
    public EquipmentCategoryDTO update(EquipmentCategoryDTO equipmentCategoryDTO) {
        LOG.debug("Request to update EquipmentCategory : {}", equipmentCategoryDTO);
        EquipmentCategory equipmentCategory = equipmentCategoryMapper.toEntity(equipmentCategoryDTO);
        equipmentCategory.setIsPersisted();
        equipmentCategory = equipmentCategoryRepository.save(equipmentCategory);
        return equipmentCategoryMapper.toDto(equipmentCategory);
    }

    @Override
    public Optional<EquipmentCategoryDTO> partialUpdate(EquipmentCategoryDTO equipmentCategoryDTO) {
        LOG.debug("Request to partially update EquipmentCategory : {}", equipmentCategoryDTO);

        return equipmentCategoryRepository
            .findById(equipmentCategoryDTO.getId())
            .map(existingEquipmentCategory -> {
                equipmentCategoryMapper.partialUpdate(existingEquipmentCategory, equipmentCategoryDTO);

                return existingEquipmentCategory;
            })
            .map(equipmentCategoryRepository::save)
            .map(equipmentCategoryMapper::toDto);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<EquipmentCategoryDTO> findOne(Long id) {
        LOG.debug("Request to get EquipmentCategory : {}", id);
        return equipmentCategoryRepository.findById(id).map(equipmentCategoryMapper::toDto);
    }

    @Override
    public void delete(Long id) {
        LOG.debug("Request to delete EquipmentCategory : {}", id);
        equipmentCategoryRepository.deleteById(id);
    }
}
